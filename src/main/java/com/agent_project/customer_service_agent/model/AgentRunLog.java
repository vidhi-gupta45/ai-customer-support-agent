package com.agent_project.customer_service_agent.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "agent_run_log")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentRunLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String userInput;

    private String toolCalled;

    @Column(columnDefinition = "TEXT")
    private String toolResult;

    @Column(columnDefinition = "TEXT")
    private String finalResponse;

    @CreationTimestamp
    private LocalDateTime timestamp;
}
