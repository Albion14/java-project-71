package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;

class DifferTest {

  private Path fetchFixturePath(String filename) throws Exception {
    URL url = getClass().getClassLoader().getResource(filename);
    URI uri = url.toURI();
    return Path.of(uri);
  }

  @Test
  void testGenerateWithJsonDefaultFormat() throws Exception {
    Path path1 = fetchFixturePath("file1.json");
    Path path2 = fetchFixturePath("file2.json");

    String expectedOutput =
        """
            {
              - follow: false
                host: hexlet.io
              - proxy: 123.234.53.22
              - timeout: 50
              + timeout: 20
              + verbose: true
            }""";

    String result = Differ.generate(path1.toString(), path2.toString());
    assertEquals(expectedOutput, result);
  }

  @Test
  void testGenerateWithYamlDefaultFormat() throws Exception {
    Path path1 = fetchFixturePath("file1.yml");
    Path path2 = fetchFixturePath("file2.yml");

    String expectedOutput =
        """
            {
              - follow: false
                host: hexlet.io
              - proxy: 123.234.53.22
              - timeout: 50
              + timeout: 20
              + verbose: true
            }""";

    String result = Differ.generate(path1.toString(), path2.toString());
    assertEquals(expectedOutput, result);
  }

  @Test
  void testGenerateWithJsonStylishFormat() throws Exception {
    Path path1 = fetchFixturePath("file1.json");
    Path path2 = fetchFixturePath("file2.json");

    String expectedOutput =
        """
            {
              - follow: false
                host: hexlet.io
              - proxy: 123.234.53.22
              - timeout: 50
              + timeout: 20
              + verbose: true
            }""";

    String result = Differ.generate(path1.toString(), path2.toString(), "stylish");
    assertEquals(expectedOutput, result);
  }

  @Test
  void testGenerateWithYamlStylishFormat() throws Exception {
    Path path1 = fetchFixturePath("file1.yml");
    Path path2 = fetchFixturePath("file2.yml");

    String expectedOutput =
        """
            {
              - follow: false
                host: hexlet.io
              - proxy: 123.234.53.22
              - timeout: 50
              + timeout: 20
              + verbose: true
            }""";

    String result = Differ.generate(path1.toString(), path2.toString(), "stylish");
    assertEquals(expectedOutput, result);
  }

  @Test
  void testGenerateWithJsonPlainFormat() throws Exception {
    Path path1 = fetchFixturePath("nested1.json");
    Path path2 = fetchFixturePath("nested2.json");

    String expectedOutput =
        """
            Property 'chars2' was updated. From [complex value] to false
            Property 'checked' was updated. From false to true
            Property 'default' was updated. From null to [complex value]
            Property 'id' was updated. From 45 to null
            Property 'key1' was removed
            Property 'key2' was added with value: 'value2'
            Property 'numbers2' was updated. From [complex value] to [complex value]
            Property 'numbers3' was removed
            Property 'numbers4' was added with value: [complex value]
            Property 'obj1' was added with value: [complex value]
            Property 'setting1' was updated. From 'Some value' to 'Another value'
            Property 'setting2' was updated. From 200 to 300
            Property 'setting3' was updated. From true to 'none'""";

    String result = Differ.generate(path1.toString(), path2.toString(), "plain");
    assertEquals(expectedOutput, result);
  }

  @Test
  void testGenerateWithYamlPlainFormat() throws Exception {
    Path path1 = fetchFixturePath("file1.yml");
    Path path2 = fetchFixturePath("file2.yml");

    String diffOutput = Differ.generate(path1.toString(), path2.toString(), "plain");

    assertTrue(diffOutput.contains("Property '"));
  }

  @Test
  void testGenerateWithJsonJsonFormat() throws Exception {
    Path path1 = fetchFixturePath("nested1.json");
    Path path2 = fetchFixturePath("nested2.json");

    String diffOutput = Differ.generate(path1.toString(), path2.toString(), "json");

    ObjectMapper jsonMapper = new ObjectMapper();
    List<?> parsedList = jsonMapper.readValue(diffOutput, List.class);

    assertFalse(parsedList.isEmpty());
    assertTrue(diffOutput.startsWith("["));
    assertTrue(diffOutput.contains("\"status\""));
    assertTrue(diffOutput.contains("\"changed\""));
  }

  @Test
  void testGenerateWithYamlJsonFormat() throws Exception {
    Path path1 = fetchFixturePath("file1.yml");
    Path path2 = fetchFixturePath("file2.yml");

    String diffOutput = Differ.generate(path1.toString(), path2.toString(), "json");

    ObjectMapper jsonMapper = new ObjectMapper();
    List<?> parsedList = jsonMapper.readValue(diffOutput, List.class);

    assertFalse(parsedList.isEmpty());
    assertTrue(diffOutput.startsWith("["));
    assertTrue(diffOutput.contains("\"status\""));
  }
}
