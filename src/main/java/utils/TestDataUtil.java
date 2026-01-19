package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class TestDataUtil {
    public static JsonNode getData(String moduleName ,String node) {
        ObjectMapper mapper = new ObjectMapper();
        String filePath = "src/test/java/testdata/" + moduleName + ".json";
        try {
            return mapper.readTree(
                    new File(filePath)
            ).get(node);
        } catch (Exception e) { throw new RuntimeException(e); }
    }
}

