package com.example.taskserver;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpPrompt;
import org.springframework.stereotype.Component;

@Component
public class TaskPrompts {

    @McpPrompt(
            name = "plan-my-day",
            description = "Create a realistic prioritized plan for the user's day.")
    public String planMyDay(
            @McpArg(
                    name = "availableHours",
                    description = "The number of hours available for focused work.",
                    required = true) String availableHours) {
        if (availableHours == null || availableHours.isBlank()) {
            throw new IllegalArgumentException("Available hours must not be blank.");
        }

        return "Help me plan my day using " + availableHours + " available hours. "
                + "Ask about my tasks if needed, prioritize the most important work, "
                + "include reasonable breaks, and keep the plan within the available time.";
    }
}
