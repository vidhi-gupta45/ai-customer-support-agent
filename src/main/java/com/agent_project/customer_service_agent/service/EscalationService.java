package com.agent_project.customer_service_agent.service;

import com.agent_project.customer_service_agent.Repository.EscalationRepository;
import com.agent_project.customer_service_agent.model.Escalation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EscalationService {

    private final EscalationRepository escalationRepository;

    public String escalate(String reason) {

        Escalation escalation = Escalation.builder()
                .reason(reason)
                .createdAt(LocalDateTime.now())
                .build();

        escalationRepository.save(escalation);

        return "Escalation created: " + reason;
    }
}
