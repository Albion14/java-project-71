package hexlet.code.formatters;

import hexlet.code.DiffBuilder;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StylishFormatter {

  public static String format(List<Map<String, Object>> diff) {
    String formattedBody =
        diff.stream().map(StylishFormatter::renderItem).collect(Collectors.joining("\n"));

    return "{\n" + formattedBody + "\n}";
  }

  private static String renderItem(Map<String, Object> node) {
    String propName = (String) node.get("key");
    String state = (String) node.get("status");

    return switch (state) {
      case "unchanged" -> "    " + propName + ": " + stringify(node.get("value"));
      case "added" -> "  + " + propName + ": " + stringify(node.get("value"));
      case "removed" -> "  - " + propName + ": " + stringify(node.get("value"));
      case "changed" ->
          "  - "
              + propName
              + ": "
              + stringify(node.get("oldValue"))
              + "\n  + "
              + propName
              + ": "
              + stringify(node.get("newValue"));
      default -> throw new IllegalArgumentException("Unknown status: " + state);
    };
  }

  private static String stringify(Object val) {
    return val == DiffBuilder.NullValue.INSTANCE ? "null" : String.valueOf(val);
  }
}
