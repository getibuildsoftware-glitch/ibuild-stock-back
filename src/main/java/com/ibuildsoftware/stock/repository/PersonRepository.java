package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.model.Person;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    /*
     * Retrieves all people for the company passed as a parameter
     */
    @Query("select p from Person p where p.company.id = :companyId")
    List<Person> findAll(@Param("companyId") Long companyId);

    /*
     * Retrieves the person for the specified company
     */
    @Query("select p from Person p where p.id = :id and p.company.id = :companyId")
    Optional<Person> findById(@Param("id") Long id, @Param("companyId") Long companyId);

    /*
     * Retrieves the person with the specified identifier value
     */
    @Query("select p from Person p where p.identifierValue = :identifierValue")
    Optional<Person> findByIdentifierValue(@Param("identifierValue") String identifierValue);

    /*
     * Retrieves the person with the specified email
     */
    @Query("select p from Person p where p.email = :email")
    Optional<Person> findByEmail(@Param("email") String email);

    /*
     * Checks whether a person uses the specified identifier value
     */
    @Query("select count(p.id) > 0 from Person p where p.identifierValue = :identifierValue")
    boolean existsByIdentifierValue(@Param("identifierValue") String identifierValue);

    /*
     * Checks whether another person uses the specified identifier value
     */
    @Query("select count(p.id) > 0 from Person p "
            + "where p.identifierValue = :identifierValue and p.id <> :id")
    boolean existsByIdentifierValueAndIdNot(
            @Param("identifierValue") String identifierValue, @Param("id") Long id);

    /*
     * Checks whether a person uses the specified email
     */
    @Query("select count(p.id) > 0 from Person p where p.email = :email")
    boolean existsByEmail(@Param("email") String email);

    /*
     * Checks whether another person uses the specified email
     */
    @Query("select count(p.id) > 0 from Person p where p.email = :email and p.id <> :id")
    boolean existsByEmailAndIdNot(@Param("email") String email, @Param("id") Long id);

    /* Deletes a person for the specified company */
    @Transactional
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from Person p where p.company.id = :companyId and p.id = :id")
    void deleteById(@Param("id") Long id, @Param("companyId") Long companyId);
}
