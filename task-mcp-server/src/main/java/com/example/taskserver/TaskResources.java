package com.example.taskserver;

import org.springaicommunity.mcp.annotation.McpResource;
import org.springframework.stereotype.Component;

@Component
public class TaskResources {

    @McpResource(
            uri = "task://guidelines",
            name = "Task Management Guidelines",
            description = "Guidelines for creating, prioritizing, and completing tasks.",
            mimeType = "text/markdown")
    public String taskGuidelines() {
        return """
                # Task management guidelines

                - Use concise, specific task titles that describe an outcome.
                - Break large pieces of work into smaller actionable tasks.
                - Confirm the task title before marking a task complete.
                - Review the task list regularly and prioritize the next action.
                """;
    }

    @McpResource(
            uri = "task://users/{userId}/profile",
            name = "User Profile",
            description = "A task-planning profile for the requested user.",
            mimeType = "text/plain")
    public String userProfile(String userId) {
        return "User profile for " + userId
                + "\nPlanning preference: concise task lists with clear next actions.";
    }
}
