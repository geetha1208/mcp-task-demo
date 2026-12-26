package com.example.taskserver;

import java.util.ArrayList;
import java.util.List;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class TaskTools {

    private final List<TaskItem> tasks = new ArrayList<>();

    @McpTool(name = "createTask", description = "Create a task with the given title.")
    public synchronized TaskItem createTask(
            @McpToolParam(description = "The title of the task.", required = true) String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title must not be blank.");
        }

        TaskItem task = new TaskItem(title.trim(), false);
        tasks.add(task);
        return task;
    }

    @McpTool(name = "listTasks", description = "List all tasks and their completion status.")
    public synchronized List<TaskItem> listTasks() {
        return List.copyOf(tasks);
    }

    @McpTool(name = "completeTask", description = "Mark the task with the given title as complete.")
    public synchronized TaskItem completeTask(
            @McpToolParam(description = "The title of the task to complete.", required = true) String title) {
        for (int i = 0; i < tasks.size(); i++) {
            TaskItem task = tasks.get(i);
            if (task.title().equals(title)) {
                TaskItem completedTask = new TaskItem(task.title(), true);
                tasks.set(i, completedTask);
                return completedTask;
            }
        }

        throw new IllegalArgumentException("No task found with title: " + title);
    }
}
