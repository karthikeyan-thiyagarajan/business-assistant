package com.karthikeyan.businessworkflow.tools;

import com.karthikeyan.businessworkflow.adk.AgentModelConfig;
import com.karthikeyan.businessworkflow.adk.TesterAgent;

/**
 * Delegation tool for the Tester Agent.
 * Tests code and reports bugs.
 */
public class DelegateToTesterTool extends AgentDelegationTool {

    public DelegateToTesterTool() {
        super(
                "delegate_to_tester",
                "Delegates to the Tester Agent to test code and report bugs. " +
                        "Input: Code implementation that passed review. " +
                        "Output: Test results with bug reports or approval if all tests pass.",
                TesterAgent.createAgent(AgentModelConfig.getModelForAgent("TesterAgent")),
                "TesterSession");
    }
}
