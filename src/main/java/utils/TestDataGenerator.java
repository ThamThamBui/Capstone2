package utils;

import java.time.Instant;
import java.util.UUID;

/**
 * Generates unique, collision-free test data for the shared demo2 server.
 */
public final class TestDataGenerator {
    private TestDataGenerator() {
    }

    public static String uniqueSuffix() {
        return Instant.now().getEpochSecond() + "_" + UUID.randomUUID().toString().substring(0, 4);
    }

    public static String uniqueUsername(String prefix) {
        return prefix + "_" + uniqueSuffix();
    }

    public static String uniqueEmail(String prefix) {
        return uniqueUsername(prefix) + "@example.test";
    }
}
