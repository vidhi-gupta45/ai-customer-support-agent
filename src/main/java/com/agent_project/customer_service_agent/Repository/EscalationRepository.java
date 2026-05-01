package com.agent_project.customer_service_agent.Repository;


import com.agent_project.customer_service_agent.model.Escalation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EscalationRepository extends JpaRepository<Escalation, Long> {
}
