package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.enun.TicketPriority;
import com.ibuildsoftware.stock.enun.TicketStatus;
import com.ibuildsoftware.stock.enun.TicketType;
import com.ibuildsoftware.stock.model.Ticket;
import com.ibuildsoftware.stock.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public List<Ticket> findAll(Long companyId) {
        return ticketRepository.findAll(companyId);
    }

    public Optional<Ticket> findById(Long id, Long companyId) {
        return ticketRepository.findById(id, companyId);
    }

    public List<Ticket> findAllByTicketStatus(TicketStatus ticketStatus, Long companyId) {
        return ticketRepository.findAllByTicketStatus(ticketStatus, companyId);
    }

    public List<Ticket> findAllByTicketPriority(TicketPriority ticketPriority, Long companyId) {
        return ticketRepository.findAllByTicketPriority(ticketPriority, companyId);
    }

    public List<Ticket> findAllByTicketType(TicketType ticketType, Long companyId) {
        return ticketRepository.findAllByTicketType(ticketType, companyId);
    }

    public List<Ticket> findAllByCustomerId(Long customerId, Long companyId) {
        return ticketRepository.findAllByCustomerId(customerId, companyId);
    }

    public List<Ticket> findAllByAssignedToUserId(Long userId, Long companyId) {
        return ticketRepository.findAllByAssignedToUserId(userId, companyId);
    }

    public void deleteById(Long id, Long companyId) {
        ticketRepository.deleteById(id, companyId);
    }
}
