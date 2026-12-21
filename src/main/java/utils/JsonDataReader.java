package utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Utility for reading JSON test data files from src/test/resources/data/.
 */
public final class JsonDataReader {
    private static final Gson GSON = new Gson();

    private JsonDataReader() {
    }

    public static <T> List<T> readList(String resourcePath, Class<T> elementType) {
        try (InputStream is = JsonDataReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new IllegalArgumentException("Test data resource not found: " + resourcePath);
            }
            Type listType = TypeToken.getParameterized(List.class, elementType).getType();
            return GSON.fromJson(new InputStreamReader(is, StandardCharsets.UTF_8), listType);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read JSON test data: " + resourcePath, e);
        }
    }

    public static <T> Object[][] readAsDataProvider(String resourcePath, Class<T> elementType) {
        List<T> items = readList(resourcePath, elementType);
        Object[][] data = new Object[items.size()][1];
        for (int i = 0; i < items.size(); i++) {
            data[i][0] = items.get(i);
        }
        return data;
    }
}
