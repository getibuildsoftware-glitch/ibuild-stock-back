package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.model.OrderItem;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    /*
     * Retrieves all order items for the order and company passed as parameters
     */
    @Query("select oi from OrderItem oi where oi.order.id = :orderId "
            + "and oi.company.id = :companyId")
    List<OrderItem> findAll(@Param("orderId") Long orderId, @Param("companyId") Long companyId);

    /*
     * Retrieves all order items for the order passed as a parameter
     */
    @Query("select oi from OrderItem oi where oi.order.id = :orderId and oi.company.id = :companyId")
    List<OrderItem> findByOrderId(@Param("orderId") Long orderId, @Param("companyId") Long companyId);

    /* Deletes an order item for the specified company */
    @Transactional
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from OrderItem oi where oi.id = :id and oi.order.id = :orderId and oi.company.id = :companyId")
    void deleteById(@Param("id") Long id, @Param("orderId") Long orderId, @Param("companyId") Long companyId);
}
