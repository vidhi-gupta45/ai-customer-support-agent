package com.agent_project.customer_service_agent.agent;


import com.agent_project.customer_service_agent.service.EscalationService;
import com.agent_project.customer_service_agent.service.NotificationLogService;
import com.agent_project.customer_service_agent.service.SupportTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class ToolExecutor {

    private final SupportTicketService ticketService;
    private final NotificationLogService notificationService;
    private final EscalationService escalationService;

    public String execute(String toolName, Map<String, Object> args) {

        switch (toolName) {

            case "create_ticket":
                String priority = (String) args.get("priority");
                String category = (String) args.get("category");

                return ticketService.createTicket(priority, category).toString();

            case "send_notification":
                String message = (String) args.get("message");

                return notificationService.sendNotification(message);

            case "escalate_to_human":
                String reason = (String) args.get("reason");

                return escalationService.escalate(reason);

            case "close_ticket":
                Integer ticketId = (Integer) args.get("ticketId");

                return ticketService.closeTicket(Long.valueOf(ticketId));

            default:
                return "Unknown tool: " + toolName;
        }
    }
}