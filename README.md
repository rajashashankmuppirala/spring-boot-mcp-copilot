# Spring Boot MCP Server — Copilot Instructions & Prompts

This server exposes tools/resources to **render Markdown prompts** and to **write `.github/copilot-instructions.md`** into a GitHub repository.

## Prereqs
- Java 21
- Maven 3.9+

## Build & Run (stdio transport)
```bash
mvn -q -e -DskipTests package
java -jar target/spring-boot-mcp-copilot-1.0.0.jar
```
The MCP server runs over **STDIO** (no listening TCP port). Your MCP client (e.g., JetBrains AI Assistant or GitHub Copilot Chat) should start this process as a command.

### Alternative (SSE/WebSocket)
Switch `spring.ai.mcp.server.transport` in `src/main/resources/application.yml` and run normally (e.g., `mvn spring-boot:run`).

## Exposed MCP capabilities

### Tools
- `listPrompts()` → Lists available prompt files under `copilot/prompts/`.
- `renderPrompt(name, args?)` → Renders a prompt by name with template args; returns rendered text + front-matter.
- `writeCopilotInstructionsFromFile(owner, repo, branch, token, file, args?)`  
  Renders `copilot/instructions/{file}.md` with `args` and writes to `.github/copilot-instructions.md` using the GitHub Contents API.

### Resources
- `instructionMd(file)` → Returns `{meta, body}` of `copilot/instructions/{file}.md` for chat context.

## Files you’ll edit
- `copilot/instructions/org-default.md` — org-wide baseline (copy into org settings if desired)
- `copilot/instructions/spring-boot-repo.md` — render to a repo
- `copilot/prompts/*.md` — reusable prompts with YAML front-matter

## Template tokens
Use `{{name}}` or `{{name|DEFAULT}}` inside MD files. Args are passed via tool calls.

## Connect in IntelliJ (JetBrains AI Assistant)
1. **IntelliJ IDEA 2025.1+** with **AI Assistant** and MCP support.
2. Go to **Settings | Tools | AI Assistant | Model Context Protocol (MCP)** and **Add** a server:
   - **Transport**: Command (STDIO)
   - **Command**: `java`
   - **Arguments**: `-jar`, `<FULL_PATH>/target/spring-boot-mcp-copilot-1.0.0.jar`
   - **Working dir**: project folder
3. After connecting, open AI chat and run:
   - `/tool listPrompts`
   - `/tool renderPrompt {"name":"spring-boot-coding","args":{"feature":"Order API","package":"com.example.orders"}}`
   - `/tool writeCopilotInstructionsFromFile {"owner":"<you>","repo":"<repo>","branch":"main","token":"<PAT>","file":"spring-boot-repo","args":{"serviceName":"orders-service"}}`

> Notes:
> - For repo instructions, GitHub looks for `.github/copilot-instructions.md`.
> - Ensure your PAT has `repo` scope.
> - Use branch protection + PRs if you prefer review over direct writes.

## Security
- The token is passed at call-time; it is **not** stored by the server. Consider using your MCP client’s secret-storage.
- Log calls at your MCP host; server prints minimal logs by default.

## License
Apache-2.0
