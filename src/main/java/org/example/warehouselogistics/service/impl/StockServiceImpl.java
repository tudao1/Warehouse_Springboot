package org.example.warehouselogistics.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.warehouselogistics.dto.StockCreateDto;
import org.example.warehouselogistics.dto.StockUpdateDto;
import org.example.warehouselogistics.entity.Product;
import org.example.warehouselogistics.entity.Stock;
import org.example.warehouselogistics.entity.Warehouse;
import org.example.warehouselogistics.repository.ProductRepository;
import org.example.warehouselogistics.repository.StockRepository;
import org.example.warehouselogistics.repository.WarehouseRepository;
import org.example.warehouselogistics.service.StockService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {
    private final StockRepository stockRepository;
    private final WarehouseRepository warehouseRepository;
    private final ProductRepository productRepository;

    @Override
    public List<Stock> getAll() {
        return stockRepository.findAll();
    }

    @Override
    public Stock getById(Long id) {
        return stockRepository.findById(id).orElseThrow(() -> new RuntimeException("Stock not found"));
    }

    @Override
    public List<Stock> getByWarehouseId(Long warehouseId) {
        return stockRepository.findByWarehouseId(warehouseId);
    }

    @Override
    public Optional<Stock> getByWarehouseIdAndProductId(Long warehouseId, Long productId) {
        return stockRepository.findByWarehouseIdAndProductId(warehouseId, productId);
    }

    @Override
    public void create(StockCreateDto dto) {
        Warehouse warehouse = warehouseRepository.findById(dto.getWarehouseId())
                .orElseThrow(() -> new RuntimeException("Warehouse not found"));
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Optional<Stock> existing = stockRepository.findByWarehouseIdAndProductId(dto.getWarehouseId(), dto.getProductId());
        if (existing.isPresent()) {
            Stock stock = existing.get();
            stock.setQuantity(stock.getQuantity() + dto.getQuantity());
            stockRepository.save(stock);
        } else {
            Stock stock = new Stock();
            stock.setWarehouse(warehouse);
            stock.setProduct(product);
            stock.setQuantity(dto.getQuantity());
            stockRepository.save(stock);
        }
    }

    @Override
    public void update(Long id, StockUpdateDto dto) {
        Stock stock = getById(id);
        stock.setQuantity(dto.getQuantity());
        stockRepository.save(stock);
    }

    @Override
    public void delete(Long id) {
        stockRepository.deleteById(id);
    }
}