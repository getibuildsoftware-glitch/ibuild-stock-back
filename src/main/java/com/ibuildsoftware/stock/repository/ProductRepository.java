package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.model.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /*
     * Retrieves all products for the company passed as a parameter
     */
    @Query("select p from Product p where p.company.id = :companyId")
    List<Product> findAll(@Param("companyId") Long companyId);

    /*
     * Retrieves all products whose name contains the specified text for the company
     */
    @Query(value = "select p.* from product p where p.company_id = :companyId "
            + "and unaccent(upper(trim(p.product_name))) "
            + "like unaccent(upper(concat('%', trim(:name), '%')))",
            nativeQuery = true)
    List<Product> findByName(@Param("name") String name, @Param("companyId") Long companyId);

    /*
     * Retrieves all products in the specified category for the company
     */
    @Query("select p from Product p where p.category.id = :categoryId "
            + "and p.company.id = :companyId")
    List<Product> findAllByCategoryId(
            @Param("categoryId") Long categoryId, @Param("companyId") Long companyId);

    /*
     * Retrieves the product with the specified SKU
     */
    @Query("select p from Product p where p.sku = :sku")
    Optional<Product> findBySku(@Param("sku") String sku);

    /*
     * Checks whether a product uses the specified SKU
     */
    @Query("select count(p.id) > 0 from Product p where p.sku = :sku")
    boolean existsBySku(@Param("sku") String sku);

    /*
     * Checks whether another product uses the specified SKU
     */
    @Query("select count(p.id) > 0 from Product p where p.sku = :sku and p.id <> :id")
    boolean existsBySkuAndIdNot(@Param("sku") String sku, @Param("id") Long id);

    /* Deletes a product for the specified company */
    @Transactional
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from Product p where p.company.id = :companyId and p.id = :id")
    void deleteById(@Param("id") Long id, @Param("companyId") Long companyId);
}
