package com.karthikeyan.businessworkflow;

import com.google.adk.web.AdkWebServer;
import com.karthikeyan.businessworkflow.adk.WorkflowOrchestratorAgent;
import com.karthikeyan.businessworkflow.adk.AgentModelConfig;

/**
 * Web Server launcher for the Multi-Agent Workflow System.
 * 
 * This starts the ADK Web UI where you can interact with the workflow
 * and see which agent made which changes in the events tab.
 * 
 * Usage:
 * mvn exec:java
 * -Dexec.mainClass=com.karthikeyan.businessworkflow.WorkflowWebServer
 * 
 * Then open your browser to: http://localhost:8080
 */
public class WorkflowWebServer {

    // ROOT_AGENT is required by ADK Web Server
    public static final com.google.adk.agents.BaseAgent ROOT_AGENT = WorkflowOrchestratorAgent
            .createAgent(AgentModelConfig.getModelForAgent("WorkflowOrchestratorAgent"));

    public static void main(String[] args) throws Exception {
        System.out.println("=".repeat(80));
        System.out.println("Multi-Agent Workflow System - Web UI");
        System.out.println("=".repeat(80));
        System.out.println();
        System.out.println("Starting ADK Web Server...");
        System.out.println();
        System.out.println("Once started, open your browser to:");
        System.out.println("  → http://localhost:8080");
        System.out.println();
        System.out.println("In the Web UI:");
        System.out.println("  1. Create a new session");
        System.out.println("  2. Enter a business requirement (e.g., 'Build a REST API for task management')");
        System.out.println("  3. Watch the workflow orchestrate across 5 agents:");
        System.out.println("     • Manager Agent - Analyzes requirements");
        System.out.println("     • Project Manager Agent - Creates resource plan");
        System.out.println("     • Developer Agent - Implements code");
        System.out.println("     • Reviewer Agent - Reviews code quality");
        System.out.println("     • Tester Agent - Tests and validates");
        System.out.println("  4. Check the 'Events' tab to see which agent made which changes!");
        System.out.println();
        System.out.println("=".repeat(80));
        System.out.println();

        // Start the ADK Web Server
        AdkWebServer.main(args);
    }
}
