package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.model.Company;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    /*
     * Retrieves the company with the specified ID
     */
    @Query("select c from Company c where c.id = :id")
    Optional<Company> findById(@Param("id") @NonNull Long id);

    /*
     * Retrieves the company associated with the specified person
     */
    @Query("select c from Company c where c.person.id = :personId")
    Optional<Company> findByPersonId(@Param("personId") Long personId);

    /*
     * Retrieves all companies using the specified plan
     */
    @Query("select c from Company c where c.plan.id = :planId")
    List<Company> findAllByPlanId(@Param("planId") Long planId);

    /*
     * Retrieves all companies with the specified plan status
     */
    @Query("select c from Company c where c.ativePlan = :ativePlan")
    List<Company> findAllByAtivePlan(@Param("ativePlan") Boolean ativePlan);

    /*
     * Retrieves all companies with the specified blockage status
     */
    @Query("select c from Company c where c.blockage = :blockage")
    List<Company> findAllByBlockage(@Param("blockage") Boolean blockage);

    /*
     * Checks whether a company is associated with the specified person
     */
    @Query("select count(c.id) > 0 from Company c where c.person.id = :personId")
    boolean existsByPersonId(@Param("personId") Long personId);
}
