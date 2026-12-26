package com.example.taskclient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.spec.McpSchema.GetPromptRequest;
import io.modelcontextprotocol.spec.McpSchema.GetPromptResult;
import io.modelcontextprotocol.spec.McpSchema.ListPromptsResult;
import io.modelcontextprotocol.spec.McpSchema.ListResourceTemplatesResult;
import io.modelcontextprotocol.spec.McpSchema.ListResourcesResult;
import io.modelcontextprotocol.spec.McpSchema.ReadResourceRequest;
import io.modelcontextprotocol.spec.McpSchema.ReadResourceResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class McpController {

    private final McpSyncClient mcpClient;

    public McpController(List<McpSyncClient> mcpClients) {
        if (mcpClients.isEmpty()) {
            throw new IllegalStateException("No MCP server connection is configured.");
        }
        this.mcpClient = mcpClients.get(0);
    }

    @GetMapping("/mcp/resources")
    public ListResourcesResult listResources() {
        return mcpClient.listResources();
    }

    @GetMapping("/mcp/resource-templates")
    public ListResourceTemplatesResult listResourceTemplates() {
        return mcpClient.listResourceTemplates();
    }

    @GetMapping("/mcp/resources/read")
    public ReadResourceResult readResource(@RequestParam String uri) {
        return mcpClient.readResource(new ReadResourceRequest(uri));
    }

    @GetMapping("/mcp/prompts")
    public ListPromptsResult listPrompts() {
        return mcpClient.listPrompts();
    }

    @GetMapping("/mcp/prompts/{name}")
    public GetPromptResult getPrompt(
            @PathVariable String name,
            @RequestParam Map<String, String> arguments) {
        return mcpClient.getPrompt(new GetPromptRequest(name, new HashMap<>(arguments)));
    }
}
