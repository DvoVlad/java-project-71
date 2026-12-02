package hexlet.code.core;

import java.util.Map;

public class Parser {
    public static Map<String, Object> parse(String content, String type) throws Exception {
        return switch (type) {
            case "application/json" -> JsonParser.parse(content);
            case "text/x-yaml" -> YamlParser.parse(content);
            default -> throw new Exception("Unsupported content format " + type);
        };
    }
}
