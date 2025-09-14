package org.example.warehouselogistics.controller.product;

import lombok.RequiredArgsConstructor;
import org.example.warehouselogistics.dto.ProductCreateDto;
import org.example.warehouselogistics.dto.ProductUpdateDto;
import org.example.warehouselogistics.entity.Product;
import org.example.warehouselogistics.service.ProductCategoryService;
import org.example.warehouselogistics.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    private final ProductCategoryService categoryService;

    @GetMapping("/list")
    public String list(Model model, @RequestParam(required = false) String keyword) {
        List<Product> products = productService.searchByKeyword(keyword);
        model.addAttribute("keyword", keyword);
        model.addAttribute("products", products);
        return "product/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("product", new ProductCreateDto());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product/create";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute ProductCreateDto dto) {
        productService.createProduct(dto);
        return "redirect:/products/list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.getProductById(id));
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @ModelAttribute ProductUpdateDto dto) {
        productService.updateProduct(id, dto);
        return "redirect:/products/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/products/list";
    }
}
