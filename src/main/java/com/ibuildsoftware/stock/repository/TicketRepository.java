package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.enun.TicketPriority;
import com.ibuildsoftware.stock.enun.TicketStatus;
import com.ibuildsoftware.stock.enun.TicketType;
import com.ibuildsoftware.stock.model.Ticket;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    /*
     * Retrieves all tickets for the company passed as a parameter
     */
    @Query("select t from Ticket t where t.company.id = :companyId")
    List<Ticket> findAll(@Param("companyId") Long companyId);

    /*
     * Retrieves the ticket for the specified company
     */
    @Query("select t from Ticket t where t.id = :id and t.company.id = :companyId")
    Optional<Ticket> findById(@Param("id") Long id, @Param("companyId") Long companyId);

    /*
     * Retrieves all tickets with the specified status for the company
     */
    @Query("select t from Ticket t where t.ticketStatus = :ticketStatus "
            + "and t.company.id = :companyId")
    List<Ticket> findAllByTicketStatus(@Param("ticketStatus") TicketStatus ticketStatus, @Param("companyId") Long companyId);

    /*
     * Retrieves all tickets with the specified priority for the company
     */
    @Query("select t from Ticket t where t.ticketPriority = :ticketPriority "
            + "and t.company.id = :companyId")
    List<Ticket> findAllByTicketPriority(
            @Param("ticketPriority") TicketPriority ticketPriority, @Param("companyId") Long companyId);

    /*
     * Retrieves all tickets with the specified type for the company
     */
    @Query("select t from Ticket t where t.ticketType = :ticketType "
            + "and t.company.id = :companyId")
    List<Ticket> findAllByTicketType(
            @Param("ticketType") TicketType ticketType, @Param("companyId") Long companyId);

    /*
     * Retrieves all tickets for the specified customer and company
     */
    @Query("select t from Ticket t where t.customer.id = :customerId "
            + "and t.company.id = :companyId")
    List<Ticket> findAllByCustomerId(
            @Param("customerId") Long customerId, @Param("companyId") Long companyId);

    /*
     * Retrieves all tickets assigned to the specified user and company
     */
    @Query("select t from Ticket t where t.assignedToUser.id = :userId "
            + "and t.company.id = :companyId")
    List<Ticket> findAllByAssignedToUserId(
            @Param("userId") Long userId, @Param("companyId") Long companyId);

    /* Deletes a ticket for the specified company */
    @Transactional
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from Ticket t where t.company.id = :companyId and t.id = :id")
    void deleteById(@Param("id") Long id, @Param("companyId") Long companyId);
}
