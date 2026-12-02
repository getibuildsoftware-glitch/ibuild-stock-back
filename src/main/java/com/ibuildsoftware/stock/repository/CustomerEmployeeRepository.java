package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.enun.CustomerEmployeeType;
import com.ibuildsoftware.stock.model.CustomerEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerEmployeeRepository extends JpaRepository<CustomerEmployee, Long> {

    /*
     * Retrieves all customer employees with the specified relationship type
     */
    @Query("select ce from CustomerEmployee ce where ce.customerEmployeeType = :customerEmployeeType")
    List<CustomerEmployee> findAllByCustomerEmployeeType(
            @Param("customerEmployeeType") CustomerEmployeeType customerEmployeeType);

    /*
     * Retrieves the customer employee associated with the specified person
     */
    @Query("select ce from CustomerEmployee ce where ce.person.id = :personId")
    Optional<CustomerEmployee> findByPersonId(@Param("personId") Long personId);

    /*
     * Retrieves the customer employee associated with the specified user
     */
    @Query("select ce from CustomerEmployee ce where ce.users.id = :userId")
    Optional<CustomerEmployee> findByUserId(@Param("userId") Long userId);

    /*
     * Checks whether a customer employee is associated with the specified person
     */
    @Query("select count(ce.id) > 0 from CustomerEmployee ce where ce.person.id = :personId")
    boolean existsByPersonId(@Param("personId") Long personId);

    /*
     * Checks whether a customer employee is associated with the specified user
     */
    @Query("select count(ce.id) > 0 from CustomerEmployee ce where ce.users.id = :userId")
    boolean existsByUserId(@Param("userId") Long userId);
}
