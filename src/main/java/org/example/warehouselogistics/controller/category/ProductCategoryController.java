package org.example.warehouselogistics.controller.category;

import lombok.RequiredArgsConstructor;
import org.example.warehouselogistics.dto.ProductCategoryCreateDto;
import org.example.warehouselogistics.dto.ProductCategoryUpdateDto;
import org.example.warehouselogistics.service.ProductCategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/category")
@RequiredArgsConstructor
public class ProductCategoryController {
    private final ProductCategoryService categoryService;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "category/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("category", new ProductCategoryCreateDto());
        return "category/create";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute ProductCategoryCreateDto dto) {
        categoryService.createCategory(dto);
        return "redirect:/category/list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("category", categoryService.getCategoryById(id));
        return "category/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @ModelAttribute ProductCategoryUpdateDto dto) {
        categoryService.updateCategory(id, dto);
        return "redirect:/category/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return "redirect:/category/list";
    }
}
