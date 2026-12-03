package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.model.Users;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {

    /*
     * Retrieves all users for the company passed as a parameter
     */
    @Query("select u from Users u where u.company.id = :companyId")
    List<Users> findAll(@Param("companyId") Long companyId);

    /*
     * Retrieves the user for the specified company
     */
    @Query("select u from Users u where u.id = :id and u.company.id = :companyId")
    Optional<Users> findById(@Param("id") Long id, @Param("companyId") Long companyId);

    /*
     * Retrieves the user by login for Spring Security authentication
     */
    @Query("select u from Users u where u.login = :login")
    Optional<Users> findByLogin(@Param("login") String login);

    /*
     * Retrieves the user by login within the specified company
     */
    @Query("select u from Users u where u.login = :login and u.company.id = :companyId")
    Optional<Users> findByLoginAndCompanyId(
            @Param("login") String login, @Param("companyId") Long companyId);

    /*
     * Retrieves the user associated with the specified customer employee and company
     */
    @Query("select u from Users u where u.customerEmployee.id = :customerEmployeeId "
            + "and u.company.id = :companyId")
    Optional<Users> findByCustomerEmployeeId(
            @Param("customerEmployeeId") Long customerEmployeeId, @Param("companyId") Long companyId);

    /*
     * Retrieves the user associated with the specified person and company
     */
    @Query("select u from Users u where u.customerEmployee.person.id = :personId "
            + "and u.company.id = :companyId")
    Optional<Users> findByPersonId(
            @Param("personId") Long personId, @Param("companyId") Long companyId);

    /*
     * Retrieves users with the specified locked status in the company
     */
    @Query("select u from Users u where u.locked = :locked and u.company.id = :companyId")
    List<Users> findAllByLocked(
            @Param("locked") Boolean locked, @Param("companyId") Long companyId);

    /*
     * Checks whether a user with the specified login exists
     */
    @Query("select count(u.id) > 0 from Users u where u.login = :login")
    boolean existsByLogin(@Param("login") String login);

    /*
     * Checks whether another user uses the specified login
     */
    @Query("select count(u.id) > 0 from Users u where u.login = :login and u.id <> :id")
    boolean existsByLoginAndIdNot(@Param("login") String login, @Param("id") Long id);

    /*
     * Checks whether a user is associated with the specified customer employee
     */
    @Query("select count(u.id) > 0 from Users u "
            + "where u.customerEmployee.id = :customerEmployeeId and u.company.id = :companyId")
    boolean existsByCustomerEmployeeId(
            @Param("customerEmployeeId") Long customerEmployeeId, @Param("companyId") Long companyId);

    /* Deletes a user for the specified company */
    @Transactional
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from Users u where u.company.id = :companyId and u.id = :id")
    void deleteById(@Param("id") Long id, @Param("companyId") Long companyId);
}
