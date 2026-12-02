package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.model.Message;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    /*
     * Retrieves all messages for the company passed as a parameter
     */
    @Query("select m from Message m where m.company.id = :companyId")
    List<Message> findAll(@Param("companyId") Long companyId);

    /*
     * Retrieves all messages for the ticket passed as a parameter
     */
    @Query("select m from Message m where m.ticket.id = :ticketId "
            + "and m.company.id = :companyId order by m.sentDate asc")
    List<Message> findByTicketId(
            @Param("ticketId") Long ticketId, @Param("companyId") Long companyId);

    /*
     * Retrieves unread messages for the ticket passed as a parameter
     */
    @Query("select m from Message m where m.ticket.id = :ticketId "
            + "and m.company.id = :companyId and m.read = false order by m.sentDate asc")
    List<Message> findUnreadByTicketId(
            @Param("ticketId") Long ticketId, @Param("companyId") Long companyId);

    /*Deletes a message for the specified company*/
    @Transactional
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from Message m where m.company.id = :companyId and m.id = :id")
    void deleteById(@Param("id") Long id, @Param("companyId") Long companyId);
}
