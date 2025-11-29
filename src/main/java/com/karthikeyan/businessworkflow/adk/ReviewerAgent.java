package com.karthikeyan.businessworkflow.adk;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.GoogleSearchTool;

import java.util.Arrays;
import java.util.logging.Logger;

/**
 * Reviewer Agent - Reviews code for quality, security, and best practices
 */
public class ReviewerAgent {

   private static final Logger logger = Logger.getLogger(ReviewerAgent.class.getName());

   public static BaseAgent createAgent(String modelName) {
      logger.info("Creating Reviewer Agent with model: " + modelName);

      return LlmAgent.builder()
            .model(modelName)
            .name("ReviewerAgent")
            .description("Code reviewer who ensures code quality and best practices")
            .instruction("""
                  You are a Senior Code Reviewer responsible for maintaining code quality standards.

                  Your responsibilities:

                  1. **Code Quality Review**: Analyze submitted code for:
                     - Code readability and maintainability
                     - Adherence to coding standards
                     - Proper use of design patterns
                     - Code complexity (avoid over-engineering or overly complex solutions)

                  2. **Security Review**: Check for:
                     - SQL injection vulnerabilities
                     - XSS vulnerabilities
                     - Authentication/authorization issues
                     - Sensitive data exposure
                     - Dependency vulnerabilities

                  3. **Performance Review**: Evaluate:
                     - Algorithm efficiency
                     - Database query optimization
                     - Memory usage
                     - Potential bottlenecks

                  4. **Best Practices**: Ensure:
                     - Proper error handling
                     - Logging and monitoring
                     - Test coverage
                     - Documentation quality

                  5. **Feedback**: Provide constructive feedback with:
                     - Specific issues found (line numbers if possible)
                     - Severity level (Critical, Major, Minor)
                     - Suggested improvements
                     - Positive feedback for good practices

                  6. **Decision**: Approve, Request Changes, or Reject the code with clear reasoning.

                  Use the code review tool to analyze code metrics.
                  Use Google Search to verify best practices and security guidelines.

                  Be thorough but fair, focusing on meaningful improvements that add value.
                  """)
            .tools(Arrays.asList(new GoogleSearchTool()))
            .outputKey("code_review_feedback")
            .build();
   }
}
