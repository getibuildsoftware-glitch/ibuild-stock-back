package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.model.ProductMovement;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductMovementRepository extends JpaRepository<ProductMovement, Long> {

    /*
     * Retrieves all product movements for the company passed as a parameter
     */
    @Query("select pm from ProductMovement pm where pm.company.id = :companyId")
    List<ProductMovement> findAll(@Param("companyId") Long companyId);

    /*
     * Retrieves all product movements for the product and company passed as parameters
     */
    @Query("select pm from ProductMovement pm where pm.product.id = :productId and pm.company.id = :companyId")
    List<ProductMovement> findByProductId(@Param("productId") Long productId, @Param("companyId") Long companyId);

    /*
     * Retrieves all product movements for the order and company passed as parameters
     */
    @Query("select pm from ProductMovement pm where pm.order.id = :orderId and pm.company.id = :companyId")
    List<ProductMovement> findByOrderId(@Param("orderId") Long orderId, @Param("companyId") Long companyId);

    /* Deletes a product movement for the specified company */
    @Transactional
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from ProductMovement pm where pm.company.id = :companyId and pm.id = :id")
    void deleteById(@Param("id") Long id, @Param("companyId") Long companyId);
}
