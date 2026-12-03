package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.enun.PlanType;
import com.ibuildsoftware.stock.model.Plan;
import jakarta.transaction.Transactional;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Long> {

    /*
     * Retrieves all plans with the specified active status
     */
    @Query("select p from Plan p where p.ative = :ative")
    List<Plan> findAllByAtive(@Param("ative") Boolean ative);

    /*
     * Retrieves all plans with the specified type
     */
    @Query("select p from Plan p where p.planType = :planType")
    List<Plan> findAllByPlanType(@Param("planType") PlanType planType);

    /*
     * Retrieves the plan with the specified name
     */
    @Query("select p from Plan p where p.name = :name")
    Optional<Plan> findByName(@Param("name") String name);

    /*Delete de um plano*/
    @Transactional
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from Plan p where p.id = :id")
    void deleteById(@Param("id") @NonNull Long id);
}
