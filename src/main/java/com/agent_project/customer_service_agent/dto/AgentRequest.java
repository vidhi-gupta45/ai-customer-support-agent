package com.agent_project.customer_service_agent.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AgentRequest {

    @NotBlank(message = "Message cannot be empty")
    private String message;
}
