package com.karthikeyan.businessworkflow.tools;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/**
 * Simple resource allocation stub (POJO)
 */
public class ResourceAllocationTool {
    private static final Logger logger = Logger.getLogger(ResourceAllocationTool.class.getName());

    public Map<String, Object> allocate(Map<String, Object> projectSpec) {
        logger.info("Allocating resources for spec: " + projectSpec);
        Map<String, Object> result = new HashMap<>();
        result.put("developers", 3);
        result.put("testers", 1);
        result.put("reviewers", 1);
        result.put("estimated_weeks", 8);
        return result;
    }
}
