package com.agent_project.customer_service_agent.service;


import com.agent_project.customer_service_agent.Repository.AgentRunLogRepository;
import com.agent_project.customer_service_agent.model.AgentRunLog;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AgentRunLogService {

    private final AgentRunLogRepository logRepository;

    public void log(String input, String tool, String result, String response) {

        AgentRunLog log = AgentRunLog.builder()
                .userInput(input)
                .toolCalled(tool)
                .toolResult(result)
                .finalResponse(response)
                .timestamp(LocalDateTime.now())
                .build();

        logRepository.save(log);
    }
}
