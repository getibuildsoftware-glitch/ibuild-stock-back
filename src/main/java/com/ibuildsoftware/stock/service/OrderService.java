package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.enun.OrderStatus;
import com.ibuildsoftware.stock.enun.OrderType;
import com.ibuildsoftware.stock.model.Orders;
import com.ibuildsoftware.stock.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Orders> findAll(Long companyId) {
        return orderRepository.findAll(companyId);
    }

    public Optional<Orders> findById(Long id, Long companyId) {
        return orderRepository.findById(id, companyId);
    }

    public List<Orders> findAllByOrderStatus(OrderStatus orderStatus, Long companyId) {
        return orderRepository.findAllByOrderStatus(orderStatus, companyId);
    }

    public List<Orders> findAllByOrderType(OrderType orderType, Long companyId) {
        return orderRepository.findAllByOrderType(orderType, companyId);
    }

    public List<Orders> findAllByCustomerId(Long customerId, Long companyId) {
        return orderRepository.findAllByCustomerId(customerId, companyId);
    }

    public List<Orders> findAllBySellerId(Long sellerId, Long companyId) {
        return orderRepository.findAllBySellerId(sellerId, companyId);
    }

    public void deleteById(Long id, Long companyId) {
        orderRepository.deleteById(id, companyId);
    }
}
