package com.agent_project.customer_service_agent.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "support_ticket")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupportTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String category;   // BILLING, TECH

    private String priority;   // LOW, MEDIUM, HIGH

    private String status;     // OPEN, CLOSED

    @CreationTimestamp
    private LocalDateTime createdAt;
}