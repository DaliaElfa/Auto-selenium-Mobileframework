package utils;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.openqa.selenium.By;

import java.io.File;
import java.io.IOException;

public class ObjectsReaderManager {

    private static final String BASE_PATH = System.getProperty("user.dir")+"\\src\\main\\java\\pages\\Objects\\";

    public static By getBy(String elementName, String className, String moduleName)
    {
        try {
            // Build JSON file path
            String filePath = BASE_PATH + moduleName + "\\Obj.json";

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(new File(filePath));

            // Navigate to section like "Home"
            JsonNode classNode = root.path(className);
            if (classNode.isMissingNode()) {
                throw new RuntimeException("Class name not found in JSON: " + className);
            }

            // Key composed dynamically
            String locatorKey = ConfigReader.get("platform") + ConfigReader.get("language"); // e.g., AndroidEnglish

            // Loop through objects inside the class array
            for (JsonNode node : classNode) {
                JsonNode elementNode = node.get(elementName);
                if (elementNode != null) {
                    JsonNode locatorNode = elementNode.get(0).get(locatorKey);

                    if (locatorNode == null || locatorNode.isMissingNode()) {
                        throw new RuntimeException("Locator not found for: " + locatorKey);
                    }
                    if (locatorNode.asText().contains("/")) {
                        return By.xpath(locatorNode.asText());
                    } else {
                        return By.id(locatorNode.asText());
                    }
                }
            }
            throw new RuntimeException("Element not found: " + elementName);

        } catch (IOException e) {
            throw new RuntimeException("Error reading JSON", e);
        }
    }
}

