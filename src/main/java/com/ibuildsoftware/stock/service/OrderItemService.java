package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.model.OrderItem;
import com.ibuildsoftware.stock.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public List<OrderItem> findAll(Long orderId, Long companyId) {
        return orderItemRepository.findAll(orderId, companyId);
    }

    public List<OrderItem> findByOrderId(Long orderId, Long companyId) {
        return orderItemRepository.findByOrderId(orderId, companyId);
    }

    public void deleteById(Long id, Long orderId, Long companyId) {
        orderItemRepository.deleteById(id, orderId, companyId);
    }
}
