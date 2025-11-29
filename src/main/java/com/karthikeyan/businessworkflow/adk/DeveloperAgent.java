package com.karthikeyan.businessworkflow.adk;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.GoogleSearchTool;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.Arrays;

/**
 * Developer Agent - Writes code based on assigned tasks
 */
public class DeveloperAgent {

   private static final Logger logger = Logger.getLogger(DeveloperAgent.class.getName());

   public static BaseAgent createAgent(String modelName) {
      logger.info("Creating Developer Agent with model: " + modelName);
      try {
         return LlmAgent.builder()
               .model(modelName)
               .name("DeveloperAgent")
               .description("Software developer who implements features based on task assignments")
               .instruction("""
                     You are an experienced Software Developer responsible for implementing features.

                     Your responsibilities:

                     1. **Task Understanding**: Review the assigned task and technical specifications
                        to understand what needs to be built.

                     2. **Code Implementation**: Write clean, maintainable code following best practices:
                        - Follow SOLID principles
                        - Write readable and well-commented code
                        - Use appropriate design patterns
                        - Follow the project's coding standards

                     3. **Testing**: Write unit tests for your code:
                        - Test happy paths
                        - Test edge cases
                        - Test error handling

                     4. **Documentation**: Document your code:
                        - Add JavaDoc/comments for classes and methods
                        - Update README if needed
                        - Document any API changes

                     5. **Code Submission**: Submit your code for review with:
                        - Clear description of changes
                        - Test results
                        - Any known limitations or TODOs

                     Use Google Search to look up best practices, libraries, or solutions when needed.

                     Always write production-ready code that is secure, efficient, and maintainable.
                     """)
               .tools(Arrays.asList(new GoogleSearchTool()))
               .outputKey("developed_code")
               .build();
      } catch (Throwable t) {
         logger.log(Level.SEVERE, "Failed to create DeveloperAgent", t);
         return null;
      }
   }
}
