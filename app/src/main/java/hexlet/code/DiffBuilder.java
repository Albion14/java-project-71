package hexlet.code;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class DiffBuilder {

  public static List<Map<String, Object>> build(
      Map<String, Object> data1, Map<String, Object> data2) throws Exception {

    Set<String> sortedKeys = new TreeSet<>(data1.keySet());
    sortedKeys.addAll(data2.keySet());

    List<Map<String, Object>> diffList = new ArrayList<>();

    for (String key : sortedKeys) {
      boolean hasFirst = data1.containsKey(key);
      boolean hasSecond = data2.containsKey(key);

      if (hasFirst && hasSecond) {
        Object val1 = data1.get(key);
        Object val2 = data2.get(key);

        if (Objects.equals(val1, val2)) {
          diffList.add(Map.of("key", key, "status", "unchanged", "value", wrapNull(val1)));
        } else {
          diffList.add(
              Map.of(
                  "key",
                  key,
                  "status",
                  "changed",
                  "oldValue",
                  wrapNull(val1),
                  "newValue",
                  wrapNull(val2)));
        }
      } else if (hasFirst) {
        diffList.add(Map.of("key", key, "status", "removed", "value", wrapNull(data1.get(key))));
      } else if (hasSecond) {
        diffList.add(Map.of("key", key, "status", "added", "value", wrapNull(data2.get(key))));
      } else {
        throw new Exception("Unknown key: " + key);
      }
    }

    return diffList;
  }

  private static Object wrapNull(Object val) {
    return val == null ? NullValue.INSTANCE : val;
  }

  public enum NullValue {
    INSTANCE
  }
}
