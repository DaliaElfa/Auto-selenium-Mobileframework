package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class TestDataUtil {
    public static JsonNode getData(String node) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readTree(
                    new File("src/test/java/testdata/loginTestData.json")
            ).get(node);
        } catch (Exception e) { throw new RuntimeException(e); }
    }
}

