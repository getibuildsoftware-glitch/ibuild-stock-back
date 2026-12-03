package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.enun.OrderStatus;
import com.ibuildsoftware.stock.enun.OrderType;
import com.ibuildsoftware.stock.model.Orders;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Long> {

    /*
     * Retrieves all orders for the company passed as a parameter
     */
    @Query("select o from Orders o where o.company.id = :companyId")
    List<Orders> findAll(@Param("companyId") Long companyId);

    /*
     * Retrieves the order for the specified company
     */
    @Query("select o from Orders o where o.id = :id and o.company.id = :companyId")
    Optional<Orders> findById(@Param("id") Long id, @Param("companyId") Long companyId);

    /*
     * Retrieves all orders with the specified status for the company
     */
    @Query("select o from Orders o where o.orderStatus = :orderStatus and o.company.id = :companyId")
    List<Orders> findAllByOrderStatus(@Param("orderStatus") OrderStatus orderStatus, @Param("companyId") Long companyId);

    /*
     * Retrieves all orders with the specified type for the company
     */
    @Query("select o from Orders o where o.orderType = :orderType and o.company.id = :companyId")
    List<Orders> findAllByOrderType(@Param("orderType") OrderType orderType, @Param("companyId") Long companyId);

    /*
     * Retrieves all orders for the specified customer and company
     */
    @Query("select o from Orders o where o.customer.id = :customerId and o.company.id = :companyId")
    List<Orders> findAllByCustomerId(@Param("customerId") Long customerId, @Param("companyId") Long companyId);

    /*
     * Retrieves all orders for the specified seller and company
     */
    @Query("select o from Orders o where o.seller.id = :sellerId and o.company.id = :companyId")
    List<Orders> findAllBySellerId(@Param("sellerId") Long sellerId, @Param("companyId") Long companyId);

    /* Deletes an order for the specified company */
    @Transactional
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from Orders o where o.company.id = :companyId and o.id = :id")
    void deleteById(@Param("id") Long id, @Param("companyId") Long companyId);
}
