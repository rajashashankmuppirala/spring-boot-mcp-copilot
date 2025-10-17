package com.shashank.mcp.resources;
import com.shashank.mcp.util.MarkdownTemplates;
import org.springaicommunity.mcp.annotation.McpResource;
import org.springframework.stereotype.Component;
import java.nio.file.Path;
@Component
public class LocalResources {
  @McpResource(uri="prompt://{name}", name="Prompt MD", description="Raw prompt MD body")
  public String prompt(String name) {
    try { return MarkdownTemplates.read(Path.of("copilot/prompts/%s.md".formatted(name))).body; }
    catch (Exception e){ return "error: " + e.getMessage(); }
  }
  @McpResource(uri="instruction://{name}", name="Instruction MD", description="Raw instruction MD body")
  public String instruction(String name) {
    try { return MarkdownTemplates.read(Path.of("copilot/instructions/%s.md".formatted(name))).body; }
    catch (Exception e){ return "error: " + e.getMessage(); }
  }
}
