package com.shashank.mcp.tools;
import com.shashank.mcp.util.MarkdownTemplates;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;
import java.nio.file.Path; import java.util.Map;
@Component
public class RenderLocalMdTools {
  @McpTool(name="renderPrompt", description="Render copilot/prompts/{name}.md with args")
  public Map<String,Object> renderPrompt(
    @McpToolParam(description="Prompt name (without .md)", required=true) String name,
    @McpToolParam(description="Template args map", required=false) Map<String,Object> args) {
    try {
      var doc = MarkdownTemplates.read(Path.of("copilot/prompts/%s.md".formatted(name)));
      String out = MarkdownTemplates.render(doc.body, args!=null?args:Map.of());
      return Map.of("name", name, "meta", doc.meta, "rendered", out);
    } catch (Exception e){ return Map.of("error", e.getMessage()); }
  }

  @McpTool(name="renderInstruction", description="Render copilot/instructions/{name}.md with args")
  public Map<String,Object> renderInstruction(
    @McpToolParam(description="Instruction name (without .md)", required=true) String name,
    @McpToolParam(description="Template args map", required=false) Map<String,Object> args) {
    try {
      var doc = MarkdownTemplates.read(Path.of("copilot/instructions/%s.md".formatted(name)));
      String out = MarkdownTemplates.render(doc.body, args!=null?args:Map.of());
      return Map.of("name", name, "meta", doc.meta, "rendered", out);
    } catch (Exception e){ return Map.of("error", e.getMessage()); }
  }
}
