package hexlet.code.formatters;

import hexlet.code.DiffBuilder;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PlainFormatter {

  public static String format(List<Map<String, Object>> diff) {
    return diff.stream()
        .filter(item -> !"unchanged".equals(item.get("status")))
        .map(PlainFormatter::renderProperty)
        .collect(Collectors.joining("\n"));
  }

  private static String renderProperty(Map<String, Object> node) {
    String property = (String) node.get("key");
    String status = (String) node.get("status");

    return switch (status) {
      case "added" ->
          "Property '" + property + "' was added with value: " + stringify(node.get("value"));
      case "removed" -> "Property '" + property + "' was removed";
      case "changed" ->
          "Property '"
              + property
              + "' was updated. From "
              + stringify(node.get("oldValue"))
              + " to "
              + stringify(node.get("newValue"));
      default -> throw new IllegalArgumentException("Unknown status: " + status);
    };
  }

  private static String stringify(Object val) {
    if (val == DiffBuilder.NullValue.INSTANCE) {
      return "null";
    }

    if (val instanceof Map || val instanceof List) {
      return "[complex value]";
    }

    if (val instanceof String) {
      return "'" + val + "'";
    }

    return String.valueOf(val);
  }
}
