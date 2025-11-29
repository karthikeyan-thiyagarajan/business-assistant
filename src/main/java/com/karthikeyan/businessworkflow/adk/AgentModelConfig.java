package com.karthikeyan.businessworkflow.adk;

import java.util.HashMap;
import java.util.Map;

/**
 * Configuration for Agent Models.
 * Allows specifying different models for different agents to optimize
 * cost/performance.
 */
public class AgentModelConfig {

    // Using Gemini 2.5 for all agents (no tool support needed)
    private static final String DEFAULT_MODEL = "gemini-2.5-flash";

    private static final Map<String, String> agentModels = new HashMap<>();

    static {
        // All agents use Gemini 2.5
        agentModels.put("WorkflowOrchestratorAgent", DEFAULT_MODEL);
        agentModels.put("ManagerAgent", DEFAULT_MODEL);
        agentModels.put("ProjectManagerAgent", DEFAULT_MODEL);
        agentModels.put("DeveloperAgent", DEFAULT_MODEL);
        agentModels.put("ReviewerAgent", DEFAULT_MODEL);
        agentModels.put("TesterAgent", DEFAULT_MODEL);
    }

    public static String getModelForAgent(String agentName) {
        return agentModels.getOrDefault(agentName, DEFAULT_MODEL);
    }

    public static void setModelForAgent(String agentName, String modelName) {
        agentModels.put(agentName, modelName);
    }
}
