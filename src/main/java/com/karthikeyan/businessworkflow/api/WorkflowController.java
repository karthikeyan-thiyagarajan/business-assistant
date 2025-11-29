package com.karthikeyan.businessworkflow.api;

import com.karthikeyan.businessworkflow.adk.WorkflowOrchestrator;
import org.springframework.web.bind.annotation.*;

/**
 * REST API endpoint for executing the multi-agent workflow.
 * This bypasses the ADK Web UI and directly executes the workflow.
 */
@RestController
@RequestMapping("/api")
public class WorkflowController {

    @PostMapping("/workflow")
    public WorkflowResponse executeWorkflow(@RequestBody WorkflowRequest request) {
        String result = WorkflowOrchestrator.executeWorkflow(request.getRequirement());
        return new WorkflowResponse(result);
    }

    public static class WorkflowRequest {
        private String requirement;

        public String getRequirement() {
            return requirement;
        }

        public void setRequirement(String requirement) {
            this.requirement = requirement;
        }
    }

    public static class WorkflowResponse {
        private String result;

        public WorkflowResponse(String result) {
            this.result = result;
        }

        public String getResult() {
            return result;
        }

        public void setResult(String result) {
            this.result = result;
        }
    }
}
