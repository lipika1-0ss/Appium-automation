package base;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class LocatorReader {

 
private JSONObject jsonObject;
    private String fileName;

  // ===== ANY ELEMENT XPATH =====
    // Matches any element — no tag restriction
   private String buildAnyElementXpath(String value) {
    String upperValue = value.toUpperCase();
    return "//*[not(self::script) and not(self::style) and contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),"
            +
            escapeXpathValue(upperValue) + ")" +
            " and not(.//*[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),"
            +
            escapeXpathValue(upperValue) + ")])" +
            "]";
}
/// ===== LOAD JSON FILE =====
    public LocatorReader(String fileName) {
        this.fileName = fileName;
        try {
            JSONParser parser = new JSONParser();
            Object obj = parser.parse(
                    new FileReader(
                            "src/test/resources/constantLabel/" + fileName));
            jsonObject = (JSONObject) obj;
            System.out.println("✅ Loaded locator file: " + fileName);
        } catch (Exception e) {
            throw new RuntimeException(
                    "❌ JSON file not found: " + fileName + " → " + e.getMessage());
        }
    }

    // ===== GET VALUE FROM JSON =====
    public String getValue(String key) {
        Object value = jsonObject.get(key);
        if (value == null) {
            throw new RuntimeException(
                    "❌ Key not found: " + key + " in " + fileName);
        }
        return value.toString().trim();
    }

    public String getValue(String section, String key) {
        JSONObject sectionObj = (JSONObject) jsonObject.get(section);
        if (sectionObj == null) {
            throw new RuntimeException(
                    "❌ Section not found: " + section + " in " + fileName);
        }
        Object value = sectionObj.get(key);
        if (value == null) {
            throw new RuntimeException(
                    "❌ Key not found: " + key +
                            " in section: " + section +
                            " in " + fileName);
        }
        return value.toString().trim();
    }

    public String getValue(String parent, String section, String key) {
        JSONObject parentObj = (JSONObject) jsonObject.get(parent);
        if (parentObj == null) {
            throw new RuntimeException(
                    "❌ Parent not found: " + parent + " in " + fileName);
        }
        JSONObject sectionObj = (JSONObject) parentObj.get(section);
        if (sectionObj == null) {
            throw new RuntimeException(
                    "❌ Section not found: " + section +
                            " under parent: " + parent +
                            " in " + fileName);
        }
        Object value = sectionObj.get(key);
        if (value == null) {
            throw new RuntimeException(
                    "❌ Key not found: " + key +
                            " in section: " + section +
                            " in " + fileName);
        }
        return value.toString().trim();
    }

private String escapeXpathValue(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return '"' + value + '"';
        }
        StringBuilder escaped = new StringBuilder("concat(");
        String[] parts = value.split("'");
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                escaped.append(", \"'\", ");
            }
            escaped.append('"').append(parts[i]).append('"');
        }
        escaped.append(")");
        return escaped.toString();
    }

 

    
}
