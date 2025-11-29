package com.karthikeyan.businessworkflow.tools;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/**
 * Simple stub to report bugs (POJO, not ADK BaseTool)
 */
public class BugReportingTool {
    private static final Logger logger = Logger.getLogger(BugReportingTool.class.getName());

    public Map<String, Object> createBug(Map<String, Object> payload) {
        logger.info("Creating bug with payload: " + payload);
        Map<String, Object> result = new HashMap<>();
        result.put("id", "BUG-1234");
        result.put("status", "created");
        return result;
    }
}
