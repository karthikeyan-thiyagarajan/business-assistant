# Multi-Model Agent Orchestration System

This project implements a sophisticated multi-agent business workflow where an **Orchestrator Agent** dynamically coordinates specialized agents (Manager, Project Manager, Developer, Reviewer, Tester) to transform business requirements into production-ready code.

## Key Features

- **Dynamic Orchestration**: The `WorkflowOrchestratorAgent` uses LLM reasoning to decide the workflow steps and delegates tasks to other agents via tools.
- **Multi-Model Support**: Each agent can be configured with a specific LLM model (e.g., `gemini-1.5-flash-001`) via `AgentModelConfig.java` to optimize for cost and performance.
- **Web UI Visualization**: The system integrates with the ADK Web Server, allowing you to visualize the agent interactions and workflow progress in real-time.
- **Specialized Agents**:
    - **Manager**: Analyzes requirements and creates specifications.
    - **Project Manager**: Allocates resources and plans tasks.
    - **Developer**: Implements code based on specifications.
    - **Reviewer**: Reviews code for quality and security.
    - **Tester**: Validates functionality and reports bugs.

## Prerequisites

- Java 17 (JDK 17)
- Maven (3.6+)
- Google Cloud API Key (for Gemini models)

## Configuration

1.  **Set your API Key**:
    ```bash
    export GOOGLE_API_KEY=your_api_key_here
    ```

2.  **Model Configuration**:
    The default model is configured in `src/main/java/com/karthikeyan/businessworkflow/adk/AgentModelConfig.java`.
    Currently set to: `gemini-1.5-flash-001`.

## How to Run

### 1. Start the Web Server

Run the application using Maven:

```bash
mvn exec:java
```
*Note: The `pom.xml` is configured to run `com.karthikeyan.businessworkflow.WorkflowWebServer` by default.*

### 2. Use the Web UI

1.  Open your browser to [http://localhost:8080](http://localhost:8080).
2.  Click **"New Session"**.
3.  Enter a business requirement in the chat input.
    *   *Example:* "Build a simple Java calculator class with add, subtract, multiply, and divide methods."
4.  Watch the **Events** tab to see the Orchestrator delegate tasks to the specialized agents.

## Project Structure

- `src/main/java/com/karthikeyan/businessworkflow/`
    - `WorkflowWebServer.java`: Main entry point, starts the ADK Web Server.
    - `adk/`: Contains the Agent implementations (`WorkflowOrchestratorAgent`, `DeveloperAgent`, etc.) and `AgentModelConfig`.
    - `tools/`: Contains the delegation tools (`DelegateToDeveloperTool`, etc.) used by the Orchestrator.

## Troubleshooting

- **429 Quota Exceeded**: If you hit rate limits, try switching to a faster/cheaper model in `AgentModelConfig.java` or wait a minute before retrying.
- **404 Not Found (Model)**: Ensure the model name in `AgentModelConfig.java` is valid (e.g., `gemini-1.5-flash-001`).
- **Session Not Found**: If you restart the server, previous sessions are lost. Refresh the page and create a new session.
