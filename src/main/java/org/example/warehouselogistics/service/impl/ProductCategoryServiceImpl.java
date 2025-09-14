package org.example.warehouselogistics.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.warehouselogistics.dto.ProductCategoryCreateDto;
import org.example.warehouselogistics.dto.ProductCategoryUpdateDto;
import org.example.warehouselogistics.entity.ProductCategory;
import org.example.warehouselogistics.repository.ProductCategoryRepository;
import org.example.warehouselogistics.service.ProductCategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductCategoryServiceImpl implements ProductCategoryService {
    private final ProductCategoryRepository repository;

    @Override
    public List<ProductCategory> getAllCategories() {
        return repository.findAll();
    }

    @Override
    public ProductCategory getCategoryById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
    }

    @Override
    public void createCategory(ProductCategoryCreateDto dto) {
        ProductCategory category = new ProductCategory();
        category.setId(dto.getId());
        category.setName(dto.getName());
        category.setNote(dto.getNote());
        repository.save(category);
    }

    @Override
    public void updateCategory(Long id, ProductCategoryUpdateDto dto) {
        ProductCategory category = getCategoryById(id);
        category.setName(dto.getName());
        category.setNote(dto.getNote());
        repository.save(category);
    }

    @Override
    public void deleteCategory(Long id) {
        repository.deleteById(id);
    }
}
