package org.example.warehouselogistics.service;

import org.example.warehouselogistics.dto.ProductCategoryCreateDto;
import org.example.warehouselogistics.dto.ProductCategoryUpdateDto;
import org.example.warehouselogistics.entity.ProductCategory;

import java.util.List;

public interface ProductCategoryService {
    List<ProductCategory> getAllCategories();
    ProductCategory getCategoryById(Long id);
    void createCategory(ProductCategoryCreateDto dto);
    void updateCategory(Long id, ProductCategoryUpdateDto dto);
    void deleteCategory(Long id);
}
