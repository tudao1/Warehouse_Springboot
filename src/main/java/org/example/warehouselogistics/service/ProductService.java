package org.example.warehouselogistics.service;

import org.example.warehouselogistics.dto.ProductCreateDto;
import org.example.warehouselogistics.dto.ProductUpdateDto;
import org.example.warehouselogistics.entity.Product;
import org.example.warehouselogistics.entity.User;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    List<Product> searchByKeyword(String keyword);
    Product getProductById(Long id);
    void createProduct(ProductCreateDto dto);
    void updateProduct(Long id, ProductUpdateDto dto);
    void deleteProduct(Long id);
}
