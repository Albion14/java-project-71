package hexlet.code;

import java.util.ArrayList;
import java.util.LinkedHashMap;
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

      Map<String, Object> itemMap = new LinkedHashMap<>();
      itemMap.put("key", key);

      if (hasFirst && hasSecond) {
        Object val1 = data1.get(key);
        Object val2 = data2.get(key);

        if (Objects.equals(val1, val2)) {
          itemMap.put("status", "unchanged");
          itemMap.put("value", wrapNull(val1));
        } else {
          itemMap.put("status", "changed");
          itemMap.put("oldValue", wrapNull(val1));
          itemMap.put("newValue", wrapNull(val2));
        }
      } else if (hasFirst) {
        itemMap.put("status", "removed");
        itemMap.put("value", wrapNull(data1.get(key)));
      } else if (hasSecond) {
        itemMap.put("status", "added");
        itemMap.put("value", wrapNull(data2.get(key)));
      } else {
        throw new Exception("Unknown key: " + key);
      }

      diffList.add(itemMap);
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
