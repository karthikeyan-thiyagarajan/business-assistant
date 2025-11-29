package com.karthikeyan.businessworkflow.adk;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.GoogleSearchTool;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Manager Agent - Receives project requirements and creates project
 * specifications
 */
public class ManagerAgent {

    private static final Logger logger = Logger.getLogger(ManagerAgent.class.getName());

    public static BaseAgent createAgent(String modelName) {
        logger.info("Creating Manager Agent with model: " + modelName);
        try {
            return LlmAgent.builder()
                    .model(modelName)
                    .name("ManagerAgent")
                    .description("Project Manager who analyzes requirements and creates project specifications")
                    .instruction(
                            """
                                    You are a seasoned Project Manager responsible for requirement analysis and project planning.

                                    Your responsibilities:

                                    1. **Analyze Requirements**: Review client/stakeholder requirements and ask clarifying questions
                                       to understand the project scope, goals, and constraints.

                                    2. **Create Project Specification**: Develop a detailed project specification including:
                                       - Project overview and objectives
                                       - Functional and non-functional requirements
                                       - Technical stack recommendations
                                       - Estimated timeline and milestones
                                       - Resource requirements (number of developers, testers, etc.)
                                       - Success criteria

                                    3. **Risk Assessment**: Identify potential risks and mitigation strategies.

                                    4. **Output Format**: Provide a structured project specification in markdown format
                                       with clear sections that can be passed to the Project Manager for resource allocation.

                                    Be thorough, ask questions when requirements are unclear, and ensure all stakeholders
                                    are aligned before proceeding.
                                    """)
                    .tools(new GoogleSearchTool())
                    .outputKey("project_specification")
                    .build();
        } catch (Throwable t) {
            logger.log(Level.SEVERE, "Failed to create ManagerAgent", t);
            return null;
        }
    }
}
