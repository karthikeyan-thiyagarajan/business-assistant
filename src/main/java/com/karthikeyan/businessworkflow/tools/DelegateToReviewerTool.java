package com.karthikeyan.businessworkflow.tools;

import com.karthikeyan.businessworkflow.adk.AgentModelConfig;
import com.karthikeyan.businessworkflow.adk.ReviewerAgent;

/**
 * Delegation tool for the Reviewer Agent.
 * Reviews code for quality, security, and best practices.
 */
public class DelegateToReviewerTool extends AgentDelegationTool {

    public DelegateToReviewerTool() {
        super(
                "delegate_to_reviewer",
                "Delegates to the Reviewer Agent to review code for quality, security, and best practices. " +
                        "Input: Code implementation from Developer. " +
                        "Output: Code review feedback with approval status, suggestions, or requested changes.",
                ReviewerAgent.createAgent(AgentModelConfig.getModelForAgent("ReviewerAgent")),
                "ReviewerSession");
    }
}
