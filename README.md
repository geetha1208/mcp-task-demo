# MCP Task Demo

This folder contains two independent Spring Boot applications:

- `task-mcp-server`: an in-memory task MCP server on port 8081, with task tools, static and templated resources, and a parameterized prompt.
- `task-mcp-client`: a Spring AI chat host on port 8080 that discovers and invokes the server's tools, resources, and prompts over Streamable HTTP.

The projects use Spring AI 1.1.0 and Spring Boot 3.5.7.

## Run

Start the MCP server first, in one terminal:

```powershell
Set-Location .\task-mcp-server
mvn spring-boot:run
```

After it starts, open a second terminal and start the client. Set the API key in this terminal:

```powershell
Set-Location .\task-mcp-client
$env:OPENAI_API_KEY = "your-api-key"
mvn spring-boot:run
```

The client discovers MCP capabilities during startup, so the server must be available first.

## Ask the assistant

```powershell
Invoke-RestMethod -Method Get `
  -Uri "http://localhost:8080/ask?message=Create%20a%20task%20to%20prepare%20the%20demo"
```

Try listing or completing tasks by asking in natural language:

```powershell
Invoke-RestMethod -Method Get `
  -Uri "http://localhost:8080/ask?message=List%20all%20my%20tasks"

Invoke-RestMethod -Method Get `
  -Uri "http://localhost:8080/ask?message=Mark%20the%20demo%20preparation%20task%20complete"
```

The MCP server exposes the standard Streamable HTTP endpoint at `http://localhost:8081/mcp`. The Spring AI MCP client performs `tools/list` discovery and `tools/call` requests for the LLM.

## Resources and prompts

The MCP server exposes:

- Static resource `task://guidelines`.
- Resource template `task://users/{userId}/profile`.
- Prompt `plan-my-day`, which requires the `availableHours` argument.

The client provides HTTP routes for MCP discovery and retrieval:

```powershell
Invoke-RestMethod http://localhost:8080/mcp/resources
Invoke-RestMethod http://localhost:8080/mcp/resource-templates
Invoke-RestMethod -Uri "http://localhost:8080/mcp/resources/read?uri=task%3A%2F%2Fguidelines"
Invoke-RestMethod http://localhost:8080/mcp/prompts
Invoke-RestMethod "http://localhost:8080/mcp/prompts/plan-my-day?availableHours=4"
Invoke-RestMethod -Uri "http://localhost:8080/mcp/resources/read?uri=task%3A%2F%2Fusers%2Fdemo-user%2Fprofile"
```

Resources and prompts are MCP capabilities; the client routes above let an application discover and retrieve them. The `/ask` endpoint continues to expose the model-controlled task tools.
