package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.model.Message;
import com.ibuildsoftware.stock.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public List<Message> findAll(Long companyId) {
        return messageRepository.findAll(companyId);
    }

    public List<Message> findByTicketId(Long ticketId, Long companyId) {
        return messageRepository.findByTicketId(ticketId, companyId);
    }

    public List<Message> findUnreadByTicketId(Long ticketId, Long companyId) {
        return messageRepository.findUnreadByTicketId(ticketId, companyId);
    }

    public void deleteById(Long id, Long companyId) {
        messageRepository.deleteById(id, companyId);
    }
}
