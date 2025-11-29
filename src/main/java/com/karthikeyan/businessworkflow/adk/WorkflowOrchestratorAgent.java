package com.karthikeyan.businessworkflow.adk;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;

import java.util.logging.Logger;

/**
 * Workflow Orchestrator Agent - Entry point for the ADK Web UI.
 * 
 * NOTE: This is a simple LLM agent without tools.
 * For the full multi-agent workflow, use the REST API endpoint at /api/workflow
 */
public class WorkflowOrchestratorAgent {

      private static final Logger logger = Logger.getLogger(WorkflowOrchestratorAgent.class.getName());

      public static BaseAgent createAgent(String modelName) {
            logger.info("Creating Workflow Orchestrator Agent with model: " + modelName);

            return LlmAgent.builder()
                        .model(modelName)
                        .name("WorkflowOrchestratorAgent")
                        .description("Software development assistant")
                        .instruction(
                                    """
                                                You are a helpful software development assistant.

                                                When the user provides a requirement, help them by:
                                                1. Analyzing the requirement
                                                2. Suggesting an implementation approach
                                                3. Providing code examples
                                                4. Offering best practices

                                                Be concise and practical in your responses.

                                                NOTE: For the full multi-agent workflow (Manager → PM → Developer → Reviewer → Tester),
                                                the user should use the REST API endpoint: POST /api/workflow with their requirement.
                                                """)
                        .outputKey("response")
                        .build();
      }

}
