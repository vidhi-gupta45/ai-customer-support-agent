package com.agent_project.customer_service_agent.Repository;


import com.agent_project.customer_service_agent.model.AgentRunLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AgentRunLogRepository extends JpaRepository<AgentRunLog, Long> {
}
