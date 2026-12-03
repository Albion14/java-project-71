package hexlet.code.formatters;

import com.fasterxml.jackson.databind.ObjectMapper;
import hexlet.code.DiffBuilder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class JsonFormatter {

  public static String format(List<Map<String, Object>> diff) throws Exception {
    List<Map<String, Object>> sanitized = diff.stream().map(JsonFormatter::sanitizeNode).toList();

    ObjectMapper mapper = new ObjectMapper();
    return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(sanitized);
  }

  private static Map<String, Object> sanitizeNode(Map<String, Object> node) {
    Map<String, Object> resultMap = new LinkedHashMap<>();

    node.forEach(
        (key, val) -> {
          Object cleanedVal = val == DiffBuilder.NullValue.INSTANCE ? null : val;
          resultMap.put(key, cleanedVal);
        });

    return resultMap;
  }
}
