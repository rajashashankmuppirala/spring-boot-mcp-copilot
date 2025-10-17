package com.shashank.mcp.tools;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;
import java.io.IOException; import java.nio.file.*; import java.util.*; import java.util.stream.*;
@Component
public class ListLocalMdTools {
  private final Path promptsDir = Path.of("copilot/prompts");
  private final Path instructionsDir = Path.of("copilot/instructions");

  @McpTool(name="listPrompts", description="List prompt MD files under copilot/prompts")
  public List<Map<String,String>> listPrompts() {
    try {
      if (!Files.exists(promptsDir)) return List.of();
      try (Stream<Path> s = Files.list(promptsDir)) {
        return s.filter(p->p.getFileName().toString().endsWith(".md"))
          .map(p->Map.of("name", p.getFileName().toString().replace(".md",""), "path", p.toString()))
          .collect(Collectors.toList());
      }
    } catch (IOException e) { return List.of(Map.of("error", e.getMessage())); }
  }

  @McpTool(name="listInstructions", description="List instruction MD files under copilot/instructions")
  public List<Map<String,String>> listInstructions() {
    try {
      if (!Files.exists(instructionsDir)) return List.of();
      try (Stream<Path> s = Files.list(instructionsDir)) {
        return s.filter(p->p.getFileName().toString().endsWith(".md"))
          .map(p->Map.of("name", p.getFileName().toString().replace(".md",""), "path", p.toString()))
          .collect(Collectors.toList());
      }
    } catch (IOException e) { return List.of(Map.of("error", e.getMessage())); }
  }
}
