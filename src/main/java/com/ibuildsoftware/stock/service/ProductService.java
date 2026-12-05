package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.model.Product;
import com.ibuildsoftware.stock.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll(Long companyId) {
        return productRepository.findAll(companyId);
    }

    public List<Product> findByName(String name, Long companyId) {
        return productRepository.findByName(name, companyId);
    }

    public List<Product> findAllByCategoryId(Long categoryId, Long companyId) {
        return productRepository.findAllByCategoryId(categoryId, companyId);
    }

    public Optional<Product> findBySku(String sku) {
        return productRepository.findBySku(sku);
    }

    public boolean existsBySku(String sku) {
        return productRepository.existsBySku(sku);
    }

    public boolean existsBySkuAndIdNot(String sku, Long id) {
        return productRepository.existsBySkuAndIdNot(sku, id);
    }

    public void deleteById(Long id, Long companyId) {
        productRepository.deleteById(id, companyId);
    }
}
