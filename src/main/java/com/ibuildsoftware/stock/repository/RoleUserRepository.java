package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.model.RoleUser;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleUserRepository extends JpaRepository<RoleUser, Long> {

    /*
     * Retrieves all role assignments for the specified company
     */
    @Query("select ru from RoleUser ru where ru.user.company.id = :companyId")
    List<RoleUser> findAll(@Param("companyId") Long companyId);

    /*
     * Retrieves all role assignments for the specified user and company
     */
    @Query("select ru from RoleUser ru where ru.user.id = :userId and ru.user.company.id = :companyId")
    List<RoleUser> findAllByUserId(@Param("userId") Long userId, @Param("companyId") Long companyId);

    /*
     * Retrieves all users assigned to the specified role and company
     */
    @Query("select ru from RoleUser ru where ru.access.id = :roleId and ru.user.company.id = :companyId")
    List<RoleUser> findAllByRoleId(@Param("roleId") Long roleId, @Param("companyId") Long companyId);

    /*
     * Checks whether the specified role is assigned to the user in the company
     */
    @Query("select count(ru.id) > 0 from RoleUser ru "
            + "where ru.user.id = :userId and ru.access.id = :roleId "
            + "and ru.user.company.id = :companyId")
    boolean existsByUserIdAndRoleId(
            @Param("userId") Long userId, @Param("roleId") Long roleId,
            @Param("companyId") Long companyId);

    /* Removes the specified role assignment from the user in the company */
    @Transactional
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from RoleUser ru where ru.user.id = :userId and ru.access.id = :roleId "
            + "and ru.user.company.id = :companyId")
    void deleteByUserIdAndRoleId(
            @Param("userId") Long userId, @Param("roleId") Long roleId,
            @Param("companyId") Long companyId);
}
