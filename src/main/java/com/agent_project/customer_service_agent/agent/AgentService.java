package com.agent_project.customer_service_agent.agent;



import com.agent_project.customer_service_agent.service.AgentRunLogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AgentService {

    private final ToolExecutor toolExecutor;
    private final AgentRunLogService logService;

    @Value("${groq.api.key}")
    private String apiKey;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://api.groq.com/openai/v1/chat/completions")
            .build();

    public String process(String userMessage) {

        try {

            //  Prepare request
            Map<String, Object> request = new HashMap<>();

            request.put("model", "llama-3.1-8b-instant");

            request.put("messages", java.util.List.of(
                    Map.of(
                            "role", "system",
                            "content",
                            "You are a customer support AI agent. " +
                                    "Always respond ONLY in valid JSON. " +
                                    "Choose one tool: create_ticket, escalate_to_human, send_notification, close_ticket. " +

                                    "Example: {\"tool\":\"create_ticket\",\"priority\":\"HIGH\",\"category\":\"BILLING\"}"
                    ),
                    Map.of(
                            "role", "user",
                            "content", userMessage
                    )
            ));

            //debugging:
//            System.out.println("REQUEST: " + request);
//            System.out.println("API KEY: " + apiKey);

            //  Call Groq API
            Map<String, Object> response = webClient.post()
                    .uri("https://api.groq.com/openai/v1/chat/completions")
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .bodyValue(request)
                    .retrieve()
                    .onStatus(
                            status -> status.isError(),
                            clientResponse -> clientResponse.bodyToMono(String.class)
                                    .map(errorBody -> {
                                        System.out.println("GROQ ERROR RESPONSE: " + errorBody);
                                        return new RuntimeException(errorBody);
                                    })
                    )
                    .bodyToMono(Map.class)
                    .block();

            //  Extract response text
            Map choice = (Map) ((java.util.List<?>) response.get("choices")).get(0);
            Map message = (Map) choice.get("message");

            String content = (String) message.get("content");

            //  Clean response (in case extra text comes)
            content = extractJson(content);

            // Convert JSON → Map
            Map<String, Object> aiResponse = objectMapper.readValue(content, Map.class);

            String toolName = (String) aiResponse.get("tool");

            if (toolName == null) {
                return "AI did not return a valid tool.";
            }

            aiResponse.remove("tool");

            //  Execute tool
            String result = toolExecutor.execute(toolName, aiResponse);

            //  Log
            logService.log(userMessage, toolName, result, result);

            return result;

        } catch (Exception e) {
            e.printStackTrace();

            logService.log(userMessage, "ERROR", e.getMessage(), "Failure");

            return "Something went wrong while processing your request.";
        }
    }

    //  extract JSON from messy output
    private String extractJson(String text) {
        int start = text.indexOf("{");
        int end = text.lastIndexOf("}");

        if (start != -1 && end != -1) {
            return text.substring(start, end + 1);
        }
        return text;
    }
}
