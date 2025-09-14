//package org.example.warehouselogistics.controller;
//
//import jakarta.validation.Valid;
//import org.example.warehouselogistics.dto.ShipmentCreateDto;
//import org.example.warehouselogistics.dto.ShipmentUpdateDto;
//import org.example.warehouselogistics.entity.Shipment;
//import org.example.warehouselogistics.service.DriverService;
//import org.example.warehouselogistics.service.OrderService;
//import org.example.warehouselogistics.service.ShipmentService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.mvc.support.RedirectAttributes;
//
//import java.util.List;
//
//@Controller
//@RequestMapping("/shipments")
//public class ShipmentController {
//
//    private final ShipmentService shipmentService;
//    private final OrderService orderService;
//    private final DriverService driverService;
//
//    @Autowired
//    public ShipmentController(ShipmentService shipmentService, OrderService orderService, DriverService driverService) {
//        this.shipmentService = shipmentService;
//        this.orderService = orderService;
//        this.driverService = driverService;
//    }
//
//    /** Hiển thị danh sách vận chuyển */
//    @GetMapping("/list")
//    public String listShipments(Model model, @ModelAttribute("message") String message) {
//        List<Shipment> shipments = shipmentService.getAllShipments();
//        model.addAttribute("shipments", shipments);
//        model.addAttribute("message", message);
//        return "shipment/list";
//    }
//
//    /** Hiển thị form tạo vận chuyển */
//    @GetMapping("/create")
//    public String showCreateForm(Model model) {
//        model.addAttribute("shipment", new ShipmentCreateDto());
//        model.addAttribute("orders", orderService.getAllOrders());
//        model.addAttribute("drivers", driverService.getAllDrivers());
//        return "shipment/create";
//    }
//
//    /** Xử lý tạo vận chuyển */
//    @PostMapping("/create")
//    public String createShipment(@Valid @ModelAttribute("shipment") ShipmentCreateDto dto,
//                                 BindingResult bindingResult,
//                                 Model model,
//                                 RedirectAttributes redirectAttributes) {
//        if (bindingResult.hasErrors()) {
//            model.addAttribute("orders", orderService.getAllOrders());
//            model.addAttribute("drivers", driverService.getAllDrivers());
//            return "shipment/create";
//        }
//        shipmentService.createShipment(dto);
//        redirectAttributes.addFlashAttribute("message", "✅ Vận chuyển được tạo thành công!");
//        return "redirect:/shipments/list";
//    }
//
//    /** Hiển thị form chỉnh sửa vận chuyển */
//    @GetMapping("/edit/{id}")
//    public String showEditForm(@PathVariable Long id, Model model) {
//        Shipment shipment = shipmentService.getShipmentById(id);
//        ShipmentUpdateDto dto = new ShipmentUpdateDto();
//        dto.setOrderId(shipment.getOrder().getId());
//        dto.setDriverId(shipment.getDriver().getId());
//        dto.setAssignedAt(shipment.getAssignedAt());
//        dto.setDeliveredAt(shipment.getDeliveredAt());
//
//        model.addAttribute("shipment", dto);
//        model.addAttribute("id", id);
//        model.addAttribute("orders", orderService.getAllOrders());
//        model.addAttribute("drivers", driverService.getAllDrivers());
//        return "shipment/edit";
//    }
//
//    /** Xử lý cập nhật vận chuyển */
//    @PostMapping("/edit/{id}")
//    public String updateShipment(@PathVariable Long id,
//                                 @Valid @ModelAttribute("shipment") ShipmentUpdateDto dto,
//                                 BindingResult bindingResult,
//                                 Model model,
//                                 RedirectAttributes redirectAttributes) {
//        if (bindingResult.hasErrors()) {
//            model.addAttribute("id", id);
//            model.addAttribute("orders", orderService.getAllOrders());
//            model.addAttribute("drivers", driverService.getAllDrivers());
//            return "shipment/edit";
//        }
//        shipmentService.updateShipment(id, dto);
//        redirectAttributes.addFlashAttribute("message", "✅ Vận chuyển được cập nhật thành công!");
//        return "redirect:/shipments/list";
//    }
//
//    /** Xóa vận chuyển */
//    @GetMapping("/delete/{id}")
//    public String deleteShipment(@PathVariable Long id, RedirectAttributes redirectAttributes) {
//        try {
//            shipmentService.deleteShipment(id);
//            redirectAttributes.addFlashAttribute("message", "🗑 Vận chuyển được xóa thành công!");
//        } catch (Exception e) {
//            redirectAttributes.addFlashAttribute("error", "❌ Lỗi khi xóa vận chuyển: " + e.getMessage());
//        }
//        return "redirect:/shipments/list";
//    }
//
//    /** Mặc định redirect đến danh sách */
//    @GetMapping
//    public String redirectToList() {
//        return "redirect:/shipments/list";
//    }
//}