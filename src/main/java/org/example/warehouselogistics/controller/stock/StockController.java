package org.example.warehouselogistics.controller.stock;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.warehouselogistics.dto.StockCreateDto;
import org.example.warehouselogistics.dto.StockUpdateDto;
import org.example.warehouselogistics.entity.Stock;
import org.example.warehouselogistics.service.ProductService;
import org.example.warehouselogistics.service.StockService;
import org.example.warehouselogistics.service.WarehouseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/stocks")
@RequiredArgsConstructor
public class StockController {
    private final StockService stockService;
    private final WarehouseService warehouseService;
    private final ProductService productService;

    @GetMapping("/list")
    public String list(Model model) {
        List<Stock> stocks = stockService.getAll();

        // Sort theo ID kho (null cho về -1 để không lỗi)
        stocks.sort(Comparator.comparingLong(
                s -> s.getWarehouse() != null ? s.getWarehouse().getId() : -1L
        ));

        // Gom nhóm lại theo kho, giữ đúng thứ tự
        Map<Long, List<Stock>> grouped = stocks.stream()
                .collect(Collectors.groupingBy(
                        s -> s.getWarehouse() != null ? s.getWarehouse().getId() : -1L,
                        LinkedHashMap::new,  // giữ thứ tự khi stream đã sort
                        Collectors.toList()
                ));

        // Map thêm tên kho để Thymeleaf hiển thị
        Map<String, List<Stock>> groupedByName = new LinkedHashMap<>();
        grouped.forEach((id, list) -> {
            String name = (list.get(0).getWarehouse() != null)
                    ? list.get(0).getWarehouse().getName()
                    : "Không rõ";
            groupedByName.put(name, list);
        });

        model.addAttribute("stocksGroupedByWarehouse", groupedByName);
        return "stock/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("stock", new StockCreateDto());
        model.addAttribute("warehouses", warehouseService.getAllWarehouses());
        model.addAttribute("products", productService.getAllProducts());
        return "stock/create";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute StockCreateDto dto) {
        stockService.create(dto);
        return "redirect:/stocks/list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Stock stock = stockService.getById(id);

        StockUpdateDto dto = new StockUpdateDto();
        dto.setId(stock.getId());
        dto.setWarehouseId(stock.getWarehouse().getId());
        dto.setProductId(stock.getProduct().getId());
        dto.setQuantity(stock.getQuantity());

        model.addAttribute("stock", dto);
        model.addAttribute("warehouses", warehouseService.getAllWarehouses());
        model.addAttribute("products", productService.getAllProducts());

        return "stock/edit";  // Giả sử template ở stock/edit.html
    }

    @PostMapping("/edit")
    public String updateStock(@Valid @ModelAttribute("stock") StockUpdateDto dto,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "stock/edit";
        }
        stockService.update(dto.getId(), dto);
        redirectAttributes.addFlashAttribute("message", "✅ Stock updated successfully!");
        return "redirect:/stocks/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        stockService.delete(id);
        return "redirect:/stocks/list";
    }
}
