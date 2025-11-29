package com.karthikeyan.businessworkflow.tools;

import com.karthikeyan.businessworkflow.adk.AgentModelConfig;
import com.karthikeyan.businessworkflow.adk.ProjectManagerAgent;

/**
 * Delegation tool for the Project Manager Agent.
 * Allocates resources and creates project plans.
 */
public class DelegateToPMTool extends AgentDelegationTool {

    public DelegateToPMTool() {
        super(
                "delegate_to_project_manager",
                "Delegates to the Project Manager Agent to allocate resources and create project plans. " +
                        "Input: Project specification from Manager. " +
                        "Output: Resource allocation plan with task breakdown, sprint structure, and timeline.",
                ProjectManagerAgent.createAgent(AgentModelConfig.getModelForAgent("ProjectManagerAgent")),
                "ProjectManagerSession");
    }
}
