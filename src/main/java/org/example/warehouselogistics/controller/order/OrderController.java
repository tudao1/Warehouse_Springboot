package org.example.warehouselogistics.controller.order;

import org.example.warehouselogistics.dto.OrderCreateDto;
import org.example.warehouselogistics.entity.*;
import org.example.warehouselogistics.repository.OrderGroupRepository;
import org.example.warehouselogistics.repository.OrderStopRepository;
import org.example.warehouselogistics.repository.ProductRepository;
import org.example.warehouselogistics.repository.WarehouseRepository;
import org.example.warehouselogistics.service.OrderService;
import org.example.warehouselogistics.service.StockService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;
    private final StockService stockService;
    private final WarehouseRepository warehouseRepository;
    private final ProductRepository productRepository;
    private final OrderGroupRepository orderGroupRepository;
    private final OrderStopRepository orderStopRepository;

    public OrderController(OrderService orderService,
                           StockService stockService,
                           WarehouseRepository warehouseRepository,
                           ProductRepository productRepository,
                           OrderGroupRepository orderGroupRepository,
                           OrderStopRepository orderStopRepository) {
        this.orderService = orderService;
        this.stockService = stockService;
        this.warehouseRepository = warehouseRepository;
        this.productRepository = productRepository;
        this.orderGroupRepository = orderGroupRepository;
        this.orderStopRepository = orderStopRepository;
    }

    @GetMapping("/list")
    public String list(Model model,@RequestParam(required = false) String keyword) {
        List<Order> orders = orderService.searchByKeyWord(keyword);
        model.addAttribute("keyword", keyword);
        model.addAttribute("orders", orderService.findAll());
        return "order/list";
    }

    @GetMapping("/create")
    public String createForm(@RequestParam(required = false) Long warehouseId, Model model) {
        model.addAttribute("order", new OrderCreateDto());
        model.addAttribute("warehouses", warehouseRepository.findAll());
        model.addAttribute("stocks", warehouseId != null ?
                stockService.getByWarehouseId(warehouseId).stream()
                        .filter(stock -> stock.getQuantity() > 0)
                        .collect(Collectors.toList()) :
                Collections.emptyList());
        return "order/create";
    }

    @GetMapping("/api/warehouse/{warehouseId}/products")
    @ResponseBody
    public List<Product> getProductsByWarehouse(@PathVariable Long warehouseId) {
        return stockService.getByWarehouseId(warehouseId).stream()
                .filter(stock -> stock.getQuantity() > 0)
                .map(Stock::getProduct)
                .collect(Collectors.toList());
    }

    @PostMapping("/create")
    public String createSubmit(@ModelAttribute @Valid OrderCreateDto dto,
                               @RequestParam String type,
                               @RequestParam(required = false) Long[] destinationWarehouseIds,
                               @RequestParam Map<String, String> params) {
        // Validate source warehouse
        Warehouse source = warehouseRepository.findById(dto.getWarehouseId())
                .orElseThrow(() -> new IllegalArgumentException("Mã kho nguồn không hợp lệ"));

        // Validate order type
        if (!List.of("EXPRESS", "TRANSFER", "SALE").contains(type.toUpperCase())) {
            throw new IllegalArgumentException("Loại đơn hàng không hợp lệ: " + type);
        }

        // Validate destination warehouses
        if ("EXPRESS".equalsIgnoreCase(type)) {
            if (destinationWarehouseIds == null || destinationWarehouseIds.length != 1) {
                throw new IllegalArgumentException("Đơn EXPRESS yêu cầu đúng một kho đích");
            }
            warehouseRepository.findById(destinationWarehouseIds[0])
                    .orElseThrow(() -> new IllegalArgumentException("Mã kho đích không hợp lệ: " + destinationWarehouseIds[0]));
        } else if (destinationWarehouseIds == null || destinationWarehouseIds.length == 0) {
            throw new IllegalArgumentException("Đơn TRANSFER/SALE yêu cầu ít nhất một kho đích");
        } else {
            for (Long destId : destinationWarehouseIds) {
                warehouseRepository.findById(destId)
                        .orElseThrow(() -> new IllegalArgumentException("Mã kho đích không hợp lệ: " + destId));
            }
        }

        // Create Order
        Order order = new Order();
        order.setSourceWarehouse(source);
        order.setStatus("PENDING");
        order.setType(type.toUpperCase());
        order.setCreatedAt(Instant.now());
        order.setTotalAmount(dto.getTotalAmount());

        // Handle destination warehouses
        if ("EXPRESS".equalsIgnoreCase(type)) {
            order.setDestinationWarehouseId(destinationWarehouseIds[0]);
        } else {
            OrderGroup group = new OrderGroup();
            group.setCreatedAt(Instant.now());
            group.setTotalDistance(calculateTotalDistance(source.getId(), destinationWarehouseIds));
            group = orderGroupRepository.save(group);
            order.setOrderGroup(group);
            order.setDestinationWarehouseId(destinationWarehouseIds[0]);

            for (int i = 0; i < destinationWarehouseIds.length; i++) {
                OrderStop stop = new OrderStop();
                stop.setOrder(order);
                stop.setOrderGroup(group);
                stop.setWarehouseId(destinationWarehouseIds[i]);
                stop.setStopOrder(i + 1);
                orderStopRepository.save(stop);
            }
        }

        // Parse and validate items
        Map<Integer, OrderItem> itemMap = new HashMap<>();
        params.forEach((k, v) -> {
            if (k.startsWith("items[") && v != null && !v.isEmpty()) {
                int idx = Integer.parseInt(k.substring(6, k.indexOf(']')));
                OrderItem item = itemMap.getOrDefault(idx, new OrderItem());
                if (k.endsWith("].productId")) {
                    Product product = productRepository.findById(Long.valueOf(v))
                            .orElseThrow(() -> new IllegalArgumentException("Mã sản phẩm không hợp lệ: " + v));
                    Stock stock = stockService.getByWarehouseIdAndProductId(dto.getWarehouseId(), product.getId())
                            .orElseThrow(() -> new IllegalArgumentException("Sản phẩm " + product.getName() + " không có trong kho nguồn"));
                    if (stock.getQuantity() <= 0) {
                        throw new IllegalArgumentException("Sản phẩm " + product.getName() + " hiện không có sẵn trong kho nguồn");
                    }
                    item.setProduct(product);
                } else if (k.endsWith("].quantity")) {
                    int quantity = Integer.parseInt(v);
                    if (quantity <= 0) {
                        throw new IllegalArgumentException("Số lượng phải lớn hơn 0: " + v);
                    }
                    String productIdKey = k.replace("].quantity", "].productId");
                    String productId = params.get(productIdKey);
                    if (productId != null) {
                        Stock stock = stockService.getByWarehouseIdAndProductId(dto.getWarehouseId(), Long.valueOf(productId))
                                .orElseThrow(() -> new IllegalArgumentException("Sản phẩm không có trong kho nguồn"));
                        if (quantity > stock.getQuantity()) {
                            throw new IllegalArgumentException("Số lượng yêu cầu (" + quantity + ") vượt quá tồn kho (" + stock.getQuantity() + ")");
                        }
                    }
                    item.setQuantity(quantity);
                }
                item.setOrder(order);
                itemMap.put(idx, item);
            }
        });

        // Validate items
        if (itemMap.isEmpty()) {
            throw new IllegalArgumentException("Yêu cầu ít nhất một mặt hàng");
        }

        // Add items and calculate total amount
        itemMap.values().forEach(order::addItem);

        // Calculate shipping fee
        double shippingFee = 0.0;
        if (order.getOrderGroup() != null) {
            shippingFee = calculateShippingFee(order.getOrderGroup().getTotalDistance());
        }
        order.setShippingFee(shippingFee);

        // Save order
        orderService.save(order);
        return "redirect:/orders/list";
    }

    private double calculateTotalDistance(Long sourceWarehouseId, Long[] destinationWarehouseIds) {
        return destinationWarehouseIds.length * 10.0; // Placeholder
    }

    private double calculateShippingFee(double totalDistance) {
        double fee = 0.0;
        if (totalDistance <= 20) {
            fee = totalDistance * 10000;
        } else if (totalDistance <= 50) {
            fee = (20 * 10000) + ((totalDistance - 20) * 8000);
        } else {
            fee = (20 * 10000) + (30 * 8000) + ((totalDistance - 50) * 6000);
        }
        return fee;
    }
}