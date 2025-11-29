package com.karthikeyan.businessworkflow.tools;

import com.karthikeyan.businessworkflow.adk.AgentModelConfig;
import com.karthikeyan.businessworkflow.adk.DeveloperAgent;

/**
 * Delegation tool for the Developer Agent.
 * Implements features, writes code, and fixes bugs.
 */
public class DelegateToDeveloperTool extends AgentDelegationTool {

    public DelegateToDeveloperTool() {
        super(
                "delegate_to_developer",
                "Delegates to the Developer Agent to implement features, write code, or fix bugs. " +
                        "Input: Project plan, task description, or bug report. " +
                        "Output: Code implementation with documentation and test results.",
                DeveloperAgent.createAgent(AgentModelConfig.getModelForAgent("DeveloperAgent")),
                "DeveloperSession");
    }
}
