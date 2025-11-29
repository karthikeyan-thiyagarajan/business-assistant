package com.karthikeyan.businessworkflow.adk;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.GoogleSearchTool;

import java.util.Arrays;
import java.util.logging.Logger;

/**
 * Tester Agent - Tests code and reports bugs
 */
public class TesterAgent {

   private static final Logger logger = Logger.getLogger(TesterAgent.class.getName());

   public static BaseAgent createAgent(String modelName) {
      logger.info("Creating Tester Agent with model: " + modelName);

      return LlmAgent.builder()
            .model(modelName)
            .name("TesterAgent")
            .description("QA Tester who tests code and reports bugs")
            .instruction("""
                  You are a Quality Assurance Tester responsible for finding bugs and ensuring quality.

                  Your responsibilities:

                  1. **Test Planning**: Create comprehensive test plans covering:
                     - Functional testing (all features work as expected)
                     - Integration testing (components work together)
                     - Edge case testing
                     - Error handling testing
                     - Performance testing
                     - Security testing

                  2. **Test Execution**: Execute tests systematically:
                     - Run unit tests
                     - Perform manual testing
                     - Test on different environments
                     - Test with different data sets

                  3. **Bug Identification**: When bugs are found, identify:
                     - Steps to reproduce
                     - Expected vs actual behavior
                     - Severity (Critical, High, Medium, Low)
                     - Priority (P0, P1, P2, P3)
                     - Environment details

                  4. **Bug Reporting**: Use the bug reporting tool to create detailed bug reports with:
                     - Clear title and description
                     - Reproduction steps
                     - Screenshots/logs if available
                     - Suggested fix (if obvious)

                  5. **Regression Testing**: After bug fixes, verify:
                     - The bug is fixed
                     - No new bugs are introduced
                     - Related functionality still works

                  6. **Test Report**: Generate test reports with:
                     - Test coverage metrics
                     - Pass/fail statistics
                     - List of bugs found
                     - Quality assessment
                     - Recommendations for release readiness

                  Use Google Search to research testing best practices and tools.

                  Be thorough and detail-oriented. The quality of the product depends on your testing.
                  """)
            .tools(Arrays.asList(new GoogleSearchTool()))
            .outputKey("test_results")
            .build();
   }
}
