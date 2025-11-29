package com.karthikeyan.businessworkflow.adk;

import com.google.adk.agents.BaseAgent;
import com.google.adk.events.Event;
import com.google.adk.runner.InMemoryRunner;
import com.google.adk.sessions.Session;
import com.google.genai.types.Content;
import com.google.genai.types.Part;
import io.reactivex.rxjava3.core.Flowable;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Orchestrates the multi-agent workflow without using tool calls.
 * Programmatically invokes agents in sequence and aggregates results.
 */
public class WorkflowOrchestrator {

    private static final Logger logger = Logger.getLogger(WorkflowOrchestrator.class.getName());
    private static final String USER_ID = "workflow-user";

    /**
     * Execute the complete workflow for a given requirement.
     */
    public static String executeWorkflow(String userRequirement) {
        StringBuilder workflowOutput = new StringBuilder();

        System.out.println("\n" + "=".repeat(80));
        System.out.println("🚀 MULTI-AGENT WORKFLOW STARTED");
        System.out.println("=".repeat(80));
        System.out.println("User Requirement: " + userRequirement);
        System.out.println("=".repeat(80) + "\n");

        workflowOutput.append("=".repeat(80)).append("\n");
        workflowOutput.append("Multi-Agent Workflow Execution\n");
        workflowOutput.append("=".repeat(80)).append("\n\n");
        workflowOutput.append("User Requirement: ").append(userRequirement).append("\n\n");

        try {
            // Phase 1: Manager Agent - Analyze requirements
            System.out.println("📋 PHASE 1: PLANNING");
            System.out.println("-".repeat(80));
            System.out.println("⏳ Invoking Manager Agent to analyze requirements...");

            workflowOutput.append("Phase 1: Planning\n");
            workflowOutput.append("-".repeat(80)).append("\n");

            String managerOutput = invokeAgent(
                    ManagerAgent.createAgent(AgentModelConfig.getModelForAgent("ManagerAgent")),
                    "Analyze the following requirement and create a detailed project specification:\n"
                            + userRequirement,
                    "manager");

            System.out.println("✅ Manager Agent completed");
            System.out.println(
                    "Output preview: " + managerOutput.substring(0, Math.min(100, managerOutput.length())) + "...\n");

            workflowOutput.append("Manager Agent Output:\n").append(managerOutput).append("\n\n");

            // Phase 2: Project Manager Agent - Create resource plan
            System.out.println("📊 PHASE 2: RESOURCE PLANNING");
            System.out.println("-".repeat(80));
            System.out.println("⏳ Invoking Project Manager Agent to create resource plan...");

            workflowOutput.append("Phase 2: Resource Planning\n");
            workflowOutput.append("-".repeat(80)).append("\n");

            String pmOutput = invokeAgent(
                    ProjectManagerAgent.createAgent(AgentModelConfig.getModelForAgent("ProjectManagerAgent")),
                    "Based on this project specification, create a resource allocation plan and task breakdown:\n"
                            + managerOutput,
                    "pm");

            System.out.println("✅ Project Manager Agent completed");
            System.out.println("Output preview: " + pmOutput.substring(0, Math.min(100, pmOutput.length())) + "...\n");

            workflowOutput.append("Project Manager Output:\n").append(pmOutput).append("\n\n");

            // Phase 3: Developer Agent - Implement code
            System.out.println("💻 PHASE 3: DEVELOPMENT");
            System.out.println("-".repeat(80));
            System.out.println("⏳ Invoking Developer Agent to implement code...");

            workflowOutput.append("Phase 3: Development\n");
            workflowOutput.append("-".repeat(80)).append("\n");

            String devOutput = invokeAgent(
                    DeveloperAgent.createAgent(AgentModelConfig.getModelForAgent("DeveloperAgent")),
                    "Implement the code based on this plan:\n" + pmOutput,
                    "developer");

            System.out.println("✅ Developer Agent completed");
            System.out
                    .println("Output preview: " + devOutput.substring(0, Math.min(100, devOutput.length())) + "...\n");

            workflowOutput.append("Developer Output:\n").append(devOutput).append("\n\n");

            // Phase 4: Reviewer Agent - Review code
            System.out.println("🔍 PHASE 4: CODE REVIEW");
            System.out.println("-".repeat(80));
            System.out.println("⏳ Invoking Reviewer Agent to review code...");

            workflowOutput.append("Phase 4: Code Review\n");
            workflowOutput.append("-".repeat(80)).append("\n");

            String reviewOutput = invokeAgent(
                    ReviewerAgent.createAgent(AgentModelConfig.getModelForAgent("ReviewerAgent")),
                    "Review the following code and provide feedback:\n" + devOutput,
                    "reviewer");

            System.out.println("✅ Reviewer Agent completed");
            System.out.println(
                    "Output preview: " + reviewOutput.substring(0, Math.min(100, reviewOutput.length())) + "...\n");

            workflowOutput.append("Reviewer Output:\n").append(reviewOutput).append("\n\n");

            // Phase 5: Tester Agent - Test the code
            System.out.println("🧪 PHASE 5: TESTING");
            System.out.println("-".repeat(80));
            System.out.println("⏳ Invoking Tester Agent to test code...");

            workflowOutput.append("Phase 5: Testing\n");
            workflowOutput.append("-".repeat(80)).append("\n");

            String testOutput = invokeAgent(
                    TesterAgent.createAgent(AgentModelConfig.getModelForAgent("TesterAgent")),
                    "Test the following code and report results:\n" + devOutput + "\n\nReview feedback:\n"
                            + reviewOutput,
                    "tester");

            System.out.println("✅ Tester Agent completed");
            System.out.println(
                    "Output preview: " + testOutput.substring(0, Math.min(100, testOutput.length())) + "...\n");

            workflowOutput.append("Tester Output:\n").append(testOutput).append("\n\n");

            // Final Summary
            System.out.println("=".repeat(80));
            System.out.println("✅ WORKFLOW COMPLETE!");
            System.out.println("=".repeat(80) + "\n");

            workflowOutput.append("=".repeat(80)).append("\n");
            workflowOutput.append("Workflow Complete!\n");
            workflowOutput.append("=".repeat(80)).append("\n");

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error executing workflow", e);
            System.err.println("❌ ERROR: " + e.getMessage());
            e.printStackTrace();
            workflowOutput.append("\n\nERROR: ").append(e.getMessage()).append("\n");
        }

        return workflowOutput.toString();
    }

    /**
     * Invoke a single agent and return its output.
     */
    private static String invokeAgent(BaseAgent agent, String input, String sessionPrefix) {
        try {
            logger.log(Level.INFO, "Invoking {0}", agent.name());
            System.out.println("  → Starting " + agent.name() + "...");

            InMemoryRunner runner = new InMemoryRunner(agent);
            String sessionName = sessionPrefix + "_" + System.currentTimeMillis();
            Session session = runner.sessionService().createSession(sessionName, USER_ID).blockingGet();

            Content userMsg = Content.fromParts(Part.fromText(input));
            Flowable<Event> events = runner.runAsync(USER_ID, session.id(), userMsg);

            AtomicReference<StringBuilder> out = new AtomicReference<>(new StringBuilder());
            events.blockingForEach(event -> {
                String content = event.stringifyContent();
                if (content != null && !content.trim().isEmpty()) {
                    out.get().append(content).append("\n");
                }
            });

            String result = out.get().toString().trim();
            logger.log(Level.INFO, "{0} completed. Output length: {1} chars",
                    new Object[] { agent.name(), result.length() });

            System.out.println("  ✓ " + agent.name() + " finished (" + result.length() + " chars)");

            return result.isEmpty() ? "No output from " + agent.name() : result;

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error invoking " + agent.name(), e);
            System.err.println("  ✗ Error in " + agent.name() + ": " + e.getMessage());
            return "Error executing " + agent.name() + ": " + e.getMessage();
        }
    }
}
