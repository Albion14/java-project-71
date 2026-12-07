package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class DifferTest {

  private static final ObjectMapper MAPPER = new ObjectMapper();

  private static Path json1;
  private static Path json2;
  private static Path yaml1;
  private static Path yaml2;

  private static String expectedStylish;
  private static String expectedPlain;
  private static String expectedJson;

  @BeforeAll
  static void beforeAll() throws Exception {
    json1 = fetchFixturePath("nested1.json");
    json2 = fetchFixturePath("nested2.json");
    yaml1 = fetchFixturePath("nested1.yml");
    yaml2 = fetchFixturePath("nested2.yml");

    expectedStylish = readFixture("expected-stylish.txt");
    expectedPlain = readFixture("expected-plain.txt");
    expectedJson = readFixture("expected-json.json");
  }

  private static Path fetchFixturePath(String filename) throws Exception {
    URL url = DifferTest.class.getClassLoader()
            .getResource("fixtures/" + filename);

    if (url == null) {
      throw new IllegalStateException("Fixture not found: " + filename);
    }

    return Path.of(url.toURI());
  }

  private static String readFixture(String filename) throws Exception {
    URL url = DifferTest.class.getClassLoader()
            .getResource("fixtures/" + filename);

    if (url == null) {
      throw new IllegalStateException("Fixture not found: " + filename);
    }

    return Files.readString(
                    Path.of(url.toURI()),
                    StandardCharsets.UTF_8
            ).replace("\r\n", "\n")
            .replace("\r", "\n")
            .stripTrailing();
  }

  private void assertFormat(
          Path first,
          Path second,
          String format,
          String expected
  ) throws Exception {
    String actual = Differ.generate(
            first.toString(),
            second.toString(),
            format
    );

    if ("json".equals(format)) {
      JsonNode expectedNode = MAPPER.readTree(expected);
      JsonNode actualNode = MAPPER.readTree(actual);
      assertEquals(expectedNode, actualNode);
    } else {
      assertEquals(expected, actual.stripTrailing());
    }
  }

  // JSON input

  @Test
  void testJsonToJson() throws Exception {
    assertFormat(json1, json2, "json", expectedJson);
  }

  @Test
  void testJsonToStylish() throws Exception {
    assertFormat(json1, json2, "stylish", expectedStylish);
  }

  @Test
  void testJsonToPlain() throws Exception {
    assertFormat(json1, json2, "plain", expectedPlain);
  }

  @Test
  void testJsonToDefault() throws Exception {
    String actual = Differ.generate(json1.toString(), json2.toString());

    assertEquals(expectedStylish, actual.stripTrailing());
    assertEquals(
            Differ.generate(json1.toString(), json2.toString(), "stylish"),
            actual
    );
  }

  // YAML input

  @Test
  void testYamlToJson() throws Exception {
    assertFormat(yaml1, yaml2, "json", expectedJson);
  }

  @Test
  void testYamlToStylish() throws Exception {
    assertFormat(yaml1, yaml2, "stylish", expectedStylish);
  }

  @Test
  void testYamlToPlain() throws Exception {
    assertFormat(yaml1, yaml2, "plain", expectedPlain);
  }

  @Test
  void testYamlToDefault() throws Exception {
    String actual = Differ.generate(yaml1.toString(), yaml2.toString());

    assertEquals(expectedStylish, actual.stripTrailing());
    assertEquals(
            Differ.generate(yaml1.toString(), yaml2.toString(), "stylish"),
            actual
    );
  }
}