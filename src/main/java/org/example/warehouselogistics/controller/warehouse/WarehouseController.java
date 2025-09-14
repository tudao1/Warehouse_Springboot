package org.example.warehouselogistics.controller.warehouse;

import org.example.warehouselogistics.dto.WarehouseCreateDto;
import org.example.warehouselogistics.dto.WarehouseUpdateDto;
import org.example.warehouselogistics.entity.Warehouse;
import org.example.warehouselogistics.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/warehouses")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    /** Danh sách kho */
    @GetMapping("/list")
    public String listWarehouses(Model model, @RequestParam(required = false) String keyword, @ModelAttribute("message") String message) {
        List<Warehouse> warehouses = warehouseService.searchByKeyword(keyword);
        model.addAttribute("warehouses", warehouses);
        model.addAttribute("message", message);
        model.addAttribute("keyword", keyword);
        return "warehouse/list";
    }

    /** Form thêm kho */
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("warehouse", new WarehouseCreateDto());
        return "warehouse/create";
    }

    /** Xử lý thêm kho */
    @PostMapping("/create")
    public String createWarehouse(@Valid @ModelAttribute("warehouse") WarehouseCreateDto dto,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "warehouse/create";
        }
        warehouseService.createWarehouse(dto);
        redirectAttributes.addFlashAttribute("message", "✅ Warehouse created successfully!");
        return "redirect:/warehouses/list";
    }

    /** Form chỉnh sửa kho */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Warehouse warehouse = warehouseService.getWarehouseById(id);
        WarehouseUpdateDto dto = new WarehouseUpdateDto();
        dto.setName(warehouse.getName());
        dto.setAddress(warehouse.getAddress());
        dto.setRegion(warehouse.getRegion());
        dto.setLat(warehouse.getLat());
        dto.setLng(warehouse.getLng());

        model.addAttribute("warehouse", dto);
        model.addAttribute("id", id);
        return "warehouse/edit";
    }

    /** Xử lý update */
    @PostMapping("/edit/{id}")
    public String updateWarehouse(@PathVariable Long id,
                                  @Valid @ModelAttribute("warehouse") WarehouseUpdateDto dto,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "warehouse/edit";
        }
        warehouseService.updateWarehouse(id, dto);
        redirectAttributes.addFlashAttribute("message", "✅ Warehouse updated successfully!");
        return "redirect:/warehouses/list";
    }

    /** Xóa kho */
    @GetMapping("/delete/{id}")
    public String deleteWarehouse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        warehouseService.deleteWarehouse(id);
        redirectAttributes.addFlashAttribute("message", "🗑 Warehouse deleted successfully!");
        return "redirect:/warehouses/list";
    }

    /** Mặc định redirect */
    @GetMapping
    public String redirectToList() {
        return "redirect:/warehouses/list";
    }

    @GetMapping("/map")
    public String viewWarehousesMap(Model model) {
        List<Warehouse> warehouses = warehouseService.getAllWarehouses();
        model.addAttribute("warehouses", warehouses);
        return "warehouse/map";
    }

}
