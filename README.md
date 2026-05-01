# AI Customer Support Agent

An autonomous backend agent that handles customer support requests end-to-end — classifying complaints, selecting the right action, executing it, and logging every decision. Built with Spring Boot 4 and powered by Groq's LLaMA 3 via function calling.

---

## What it does

When a customer submits a complaint in plain English, the agent:

1. Sends the message to Groq's LLaMA 3 with a set of available tools
2. The LLM decides which tool to invoke based on the complaint's intent
3. The `ToolExecutor` dispatches the call to the matching service method
4. The result is fed back to the LLM for a final customer-facing response
5. Every step — input, tool chosen, result, response — is persisted to `AgentRunLog`

This is the **classify → act → log** agent loop, the same pattern that underpins Salesforce Agentforce and AWS Bedrock Agents.

---

## Agent tools

| Tool | Triggered when | What it does |
|---|---|---|
| `create_ticket` | Issue needs tracking | Persists a `SupportTicket` with priority + category |
| `escalate_to_human` | Complex or sensitive issue | Creates an `EscalationRecord` with reason |
| `send_notification` | Customer needs an update | Logs a `NotificationLog` entry with message + channel |
| `close_ticket` | Issue is resolved | Updates ticket status to `CLOSED` with resolution note |

---

## Tech stack

| Layer | Technology |
|---|---|
| Framework | Spring Boot 4, Spring MVC |
| AI / LLM | Groq API — LLaMA 3 with function calling |
| HTTP client | Spring WebFlux `WebClient` |
| ORM | Spring Data JPA + Hibernate |
| Database | MySQL |
| Validation | Spring Boot Validation (`@Valid`, `@NotNull`) |
| JSON | Jackson Databind |
| Boilerplate reduction | Lombok |
| Build | Maven |
| Language | Java 25 |

---

## Setup & running locally

### Prerequisites
- Java 25
- MySQL running locally
- Groq API key — free at [console.groq.com](https://console.groq.com)

### 1. Clone the repo
```bash
git clone https://github.com/vidhi-gupta45/ai-customer-support-agent.git
cd ai-customer-support-agent
```

### 2. Create the database
```sql
CREATE DATABASE customer_support_agent;
```

### 3. Configure environment
Create or edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/customer_support_agent
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update

groq.api.key=your_groq_api_key
groq.model=llama3-8b-8192
```

### 4. Run
```bash
./mvnw spring-boot:run
```

App starts at `http://localhost:8080`
---

---

## Why Groq?

Groq runs inference on custom LPU (Language Processing Unit) hardware, delivering significantly lower latency than GPU-based providers. For a real-time support agent where response speed matters, this is a meaningful architectural choice over OpenAI or standard cloud LLM APIs.

---

## Author

**Vidhi Gupta**  


