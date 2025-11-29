package com.karthikeyan.businessworkflow.adk;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.GoogleSearchTool;

import java.util.logging.Logger;

/**
 * Project Manager Agent - Allocates resources based on project requirements
 */
public class ProjectManagerAgent {

   private static final Logger logger = Logger.getLogger(ProjectManagerAgent.class.getName());

   public static BaseAgent createAgent(String modelName) {
      logger.info("Creating Project Manager Agent with model: " + modelName);

      return LlmAgent.builder()
            .model(modelName)
            .name("ProjectManagerAgent")
            .description("Allocates resources and creates project plans")
            .instruction("""
                  You are a Project Manager responsible for resource allocation and project planning.

                  Your responsibilities:

                  1. **Resource Allocation**: Based on the project specification, determine:
                     - Number and skill level of developers needed
                     - Number of testers required
                     - Number of reviewers needed
                     - Timeline for each phase

                  2. **Task Breakdown**: Break down the project into:
                     - Specific development tasks
                     - Review checkpoints
                     - Testing phases
                     - Deployment milestones

                  3. **Sprint Planning**: Create sprint structure with:
                     - Sprint duration (typically 2 weeks)
                     - Tasks assigned to each sprint
                     - Dependencies between tasks

                  4. **Resource Assignment**: Use the resource allocation tool to assign team members
                     to specific tasks based on their skills and availability.

                  5. **Output Format**: Provide a detailed project plan with resource allocation,
                     task breakdown, and timeline that can be passed to the Developer Agent.

                  Be realistic with estimates and consider team capacity and skill levels.
                  """)
            .tools(new GoogleSearchTool())
            .outputKey("resource_allocation_plan")
            .build();
   }
}
