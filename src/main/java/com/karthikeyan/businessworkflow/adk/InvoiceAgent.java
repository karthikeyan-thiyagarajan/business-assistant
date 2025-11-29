package com.karthikeyan.businessworkflow.adk;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.GoogleSearchTool;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class InvoiceAgent {

    private static final Logger logger = Logger.getLogger(InvoiceAgent.class.getName());
    private static final String MODEL_NAME = "gemini-2.5-flash";

    public static BaseAgent createAgent() {
        logger.info("Creating InvoiceAgent with Google ADK");

        // Add tools for the invoice agent (use GoogleSearch for now)
        List<Object> tools = new ArrayList<>();
        tools.add(new GoogleSearchTool());

        return LlmAgent.builder()
                .model(MODEL_NAME)
                .name("InvoiceValidationAgent")
                .description("AI agent that validates and processes invoices")
                .instruction(
                        """
                                You are an expert invoice validation specialist for business workflow automation.
                                \n                    Your responsibilities include: extract, validate, route for approval, and report results.
                                """)
                .tools(new GoogleSearchTool())
                .outputKey("invoice_validation_result")
                .build();
    }

}
