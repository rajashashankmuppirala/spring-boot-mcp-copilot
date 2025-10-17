package com.shashank.mcp.util;
import org.yaml.snakeyaml.Yaml;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.*;
public class MarkdownTemplates {
  private static final Pattern FRONT = Pattern.compile("^---\\s*\\n(.*?)\\n---\\s*\\n(.*)$", Pattern.DOTALL);
  private static final Pattern TOKEN = Pattern.compile("\\{\\{([a-zA-Z0-9_\\-]+)(\\|([^}]+))?}}");
  public static class MdDoc { public final Map<String,Object> meta; public final String body;
    public MdDoc(Map<String,Object> m, String b){this.meta=m;this.body=b;} }
  public static MdDoc read(Path file) throws IOException {
    String text = Files.readString(file, StandardCharsets.UTF_8);
    Matcher m = FRONT.matcher(text);
    if (m.find()) {
      Map<String,Object> meta = new Yaml().load(m.group(1));
      return new MdDoc(meta==null?new HashMap<>():meta, m.group(2));
    }
    return new MdDoc(new HashMap<>(), text);
  }
  public static String render(String md, Map<String,Object> args) {
    Matcher matcher = TOKEN.matcher(md); StringBuffer sb = new StringBuffer();
    while (matcher.find()) {
      String key = matcher.group(1); String def = matcher.group(3);
      Object val = args!=null?args.get(key):null;
      String rep = val!=null?String.valueOf(val):(def!=null?def:"");
      matcher.appendReplacement(sb, Matcher.quoteReplacement(rep));
    }
    matcher.appendTail(sb); return sb.toString();
  }
}
