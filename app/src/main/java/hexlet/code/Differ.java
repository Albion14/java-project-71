package hexlet.code;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Differ {

  public static String generate(String filePath1, String filePath2) throws Exception {
    return generate(filePath1, filePath2, "stylish");
  }

  public static String generate(String filePath1, String filePath2, String formatName)
      throws Exception {

    Path path1 = Path.of(filePath1);
    Path path2 = Path.of(filePath2);

    String rawContent1 = Files.readString(path1);
    String rawContent2 = Files.readString(path2);

    String dataFormat1 = getExtension(filePath1);
    String dataFormat2 = getExtension(filePath2);

    Map<String, Object> dataMap1 = Parser.parse(rawContent1, dataFormat1);
    Map<String, Object> dataMap2 = Parser.parse(rawContent2, dataFormat2);

    List<Map<String, Object>> diffTree = DiffBuilder.build(dataMap1, dataMap2);

    return Formatter.format(diffTree, formatName);
  }

  private static String getExtension(String filePath) {
    String fileName = Path.of(filePath).getFileName().toString();
    int index = fileName.lastIndexOf('.');
    return index > 0 ? fileName.substring(index + 1) : "";
  }
}
