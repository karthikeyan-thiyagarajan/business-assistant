package com.karthikeyan.businessworkflow.tools;

import com.karthikeyan.businessworkflow.adk.AgentModelConfig;
import com.karthikeyan.businessworkflow.adk.ManagerAgent;

/**
 * Delegation tool for the Manager Agent.
 * Analyzes requirements and creates project specifications.
 */
public class DelegateToManagerTool extends AgentDelegationTool {

    public DelegateToManagerTool() {
        super(
                "delegate_to_manager",
                "Delegates to the Manager Agent to analyze business requirements and create detailed project specifications. "
                        +
                        "Input: Business requirement description. " +
                        "Output: Detailed project specification with objectives, requirements, technical stack, timeline, and success criteria.",
                ManagerAgent.createAgent(AgentModelConfig.getModelForAgent("ManagerAgent")),
                "ManagerSession");
    }
}
