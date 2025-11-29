package com.karthikeyan.businessworkflow.adk;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.logging.Logger;

import com.google.adk.agents.BaseAgent;
import com.google.adk.events.Event;
import com.google.adk.runner.InMemoryRunner;
import com.google.adk.sessions.Session;
import com.google.genai.types.Content;
import com.google.genai.types.Part;
import io.reactivex.rxjava3.core.Flowable;

public class BusinessWorkflowAssistant {

    private static final Logger logger = Logger.getLogger(BusinessWorkflowAssistant.class.getName());

    private static final String NAME = "BusinessWorkflowAssistant";
    private static final String USER_ID = "business-user";

    // ROOT_AGENT needed for ADK Web UI
    public static final BaseAgent ROOT_AGENT = initAgent();

    public static void main(String[] args) {
        InMemoryRunner runner = new InMemoryRunner(ROOT_AGENT);
        Session session = runner
                .sessionService()
                .createSession(NAME, USER_ID)
                .blockingGet();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nExiting Business Workflow Assistant. Goodbye!");
        }));

        System.out.println("=== Business Workflow Assistant ===");
        System.out.println(
                "I can help you with invoice validation, approval workflows, and business process automation.");
        System.out.println("Type 'quit' to exit.\n");

        try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {
            while (true) {
                System.out.print("\nYou > ");
                String userInput = scanner.nextLine();
                if ("quit".equalsIgnoreCase(userInput)) {
                    break;
                }
                Content userMsg = Content.fromParts(Part.fromText(userInput));
                Flowable<Event> events = runner.runAsync(USER_ID, session.id(), userMsg);
                System.out.print("\nAgent > ");
                events.blockingForEach(event -> System.out.println(event.stringifyContent()));
            }
        }
    }

    public static BaseAgent initAgent() {
        logger.info("Initializing Business Workflow Assistant Agent");
        // Changed to use WorkflowOrchestratorAgent for multi-agent workflow with Web UI
        // support
        return WorkflowOrchestratorAgent.createAgent(AgentModelConfig.getModelForAgent("WorkflowOrchestratorAgent"));
    }
}
