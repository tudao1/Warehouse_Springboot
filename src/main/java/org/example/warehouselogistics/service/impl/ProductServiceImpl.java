package org.example.warehouselogistics.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.warehouselogistics.dto.ProductCreateDto;
import org.example.warehouselogistics.dto.ProductUpdateDto;
import org.example.warehouselogistics.entity.Product;
import org.example.warehouselogistics.entity.ProductCategory;
import org.example.warehouselogistics.entity.Warehouse;
import org.example.warehouselogistics.repository.ProductCategoryRepository;
import org.example.warehouselogistics.repository.ProductRepository;
import org.example.warehouselogistics.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductCategoryRepository categoryRepository;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public void createProduct(ProductCreateDto dto) {
        ProductCategory category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = new Product();
        product.setId(dto.getId());
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setWeight(dto.getWeight());
        product.setCategory(category);
        productRepository.save(product);
    }

    @Override
    public void updateProduct(Long id, ProductUpdateDto dto) {
        Product product = getProductById(id);
        ProductCategory category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setWeight(dto.getWeight());
        product.setCategory(category);
        productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
    @Override
    public List<Product> searchByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllProducts(); // Nếu keyword rỗng, trả về toàn bộ users
        }
        return productRepository.searchByKeyword(keyword.trim());
    }
}
