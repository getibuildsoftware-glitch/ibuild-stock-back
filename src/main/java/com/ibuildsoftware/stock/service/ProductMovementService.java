package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.model.ProductMovement;
import com.ibuildsoftware.stock.repository.ProductMovementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductMovementService {

    private final ProductMovementRepository productMovementRepository;

    public ProductMovementService(ProductMovementRepository productMovementRepository) {
        this.productMovementRepository = productMovementRepository;
    }

    public List<ProductMovement> findAll(Long companyId) {
        return productMovementRepository.findAll(companyId);
    }

    public List<ProductMovement> findByProductId(Long productId, Long companyId) {
        return productMovementRepository.findByProductId(productId, companyId);
    }

    public List<ProductMovement> findByOrderId(Long orderId, Long companyId) {
        return productMovementRepository.findByOrderId(orderId, companyId);
    }

    public void deleteById(Long id, Long companyId) {
        productMovementRepository.deleteById(id, companyId);
    }
}
