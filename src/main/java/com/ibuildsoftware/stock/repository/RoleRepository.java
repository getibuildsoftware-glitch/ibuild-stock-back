package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.model.Role;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    /*
     * Retrieves the role with the specified access
     */
    @Query("select r from Role r where r.access = :access")
    Optional<Role> findByAccess(@Param("access") String access);

    /*
     * Checks whether a role with the specified access exists
     */
    @Query("select count(r.id) > 0 from Role r where r.access = :access")
    boolean existsByAccess(@Param("access") String access);

    @Query("select count(r.id) > 0 from Role r where r.id = :id ")
    boolean existsById(@Param("id") @NonNull Long id);
}
