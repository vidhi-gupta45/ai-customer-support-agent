package com.agent_project.customer_service_agent.service;


import com.agent_project.customer_service_agent.Repository.SupportTicketRepository;
import com.agent_project.customer_service_agent.model.SupportTicket;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SupportTicketService {

    private final SupportTicketRepository ticketRepository;

    public SupportTicket createTicket(String priority, String category) {

        SupportTicket ticket = SupportTicket.builder()
                .priority(priority)
                .category(category)
                .status("OPEN")
                .createdAt(LocalDateTime.now())
                .build();

        return ticketRepository.save(ticket);
    }

    public String closeTicket(Long ticketId) {

        SupportTicket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticket.setStatus("CLOSED");
        ticketRepository.save(ticket);

        return "Ticket " + ticketId + " closed successfully";
    }
}