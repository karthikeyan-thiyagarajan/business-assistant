package com.karthikeyan.businessworkflow.tools;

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

import com.google.adk.tools.BaseTool;
import com.google.adk.tools.ToolContext;
import io.reactivex.rxjava3.core.Single;
import java.util.Map;

/**
 * Generic delegation tool that runs a target agent and returns its output.
 * This preserves the agent's name in events for the ADK Web UI.
 */
public class AgentDelegationTool extends BaseTool {

    private static final Logger logger = Logger.getLogger(AgentDelegationTool.class.getName());
    private static final String USER_ID = "workflow-user";

    private final BaseAgent targetAgent;
    private final String sessionPrefix;

    public AgentDelegationTool(String name, String description, BaseAgent targetAgent, String sessionPrefix) {
        super(name, description);
        this.targetAgent = targetAgent;
        this.sessionPrefix = sessionPrefix;
    }

    @Override
    public java.util.Optional<com.google.genai.types.FunctionDeclaration> declaration() {
        return java.util.Optional.of(com.google.genai.types.FunctionDeclaration.builder()
                .name(name())
                .description(description())
                .parameters(com.google.genai.types.Schema.builder()
                        .type(new com.google.genai.types.Type(com.google.genai.types.Type.Known.OBJECT))
                        .properties(Map.of(
                                "input", com.google.genai.types.Schema.builder()
                                        .type(new com.google.genai.types.Type(com.google.genai.types.Type.Known.STRING))
                                        .description("The input text or requirement for the agent.")
                                        .build()))
                        .required(java.util.Arrays.asList("input"))
                        .build())
                .build());
    }

    @Override
    public Single<Map<String, Object>> runAsync(Map<String, Object> args, ToolContext context) {
        return Single.fromCallable(() -> {
            String input = (String) args.get("input");
            if (input == null) {
                input = (String) args.get("query");
            }

            String result = execute(input);
            return Map.of("output", result);
        });
    }

    public String execute(String input) {
        if (targetAgent == null) {
            logger.log(Level.WARNING, "Target agent is null for delegation tool: {0}", name());
            return "Error: Target agent is not available.";
        }

        try {
            logger.log(Level.INFO, "Delegating to {0}", targetAgent.name());

            InMemoryRunner runner = new InMemoryRunner(targetAgent);
            String sessionName = sessionPrefix + "_" + System.currentTimeMillis();
            Session session = runner.sessionService().createSession(sessionName, USER_ID).blockingGet();

            Content userMsg = Content.fromParts(Part.fromText(input == null ? "" : input));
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
                    new Object[] { targetAgent.name(), result.length() });

            return result.isEmpty() ? "No output from " + targetAgent.name() : result;

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error delegating to " + targetAgent.name(), e);
            return "Error executing " + targetAgent.name() + ": " + e.getMessage();
        }
    }
}
