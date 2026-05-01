package com.agent_project.customer_service_agent.controller;



import com.agent_project.customer_service_agent.agent.AgentService;
import com.agent_project.customer_service_agent.dto.AgentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/agent")
@RequiredArgsConstructor
public class AgentController {

    private final AgentService agentService;

    @PostMapping("/respond")
    public ResponseEntity<String> respond(@Valid @RequestBody AgentRequest request) {

        String response = agentService.process(request.getMessage());

        return ResponseEntity.ok(response);
    }
}