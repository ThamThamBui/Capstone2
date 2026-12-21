package utils;

import java.time.Instant;
import java.util.concurrent.ThreadLocalRandom;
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

    public static String uniqueTaiKhoan(String prefix) {
        return prefix + System.currentTimeMillis() % 1000000 + ThreadLocalRandom.current().nextInt(10, 99);
    }

    public static String uniqueEmail(String prefix) {
        return uniqueUsername(prefix) + "@example.test";
    }

    public static String uniqueFullName(String prefix) {
        return prefix + " " + UUID.randomUUID().toString().substring(0, 6);
    }

    public static String uniquePhone() {
        return "09" + ThreadLocalRandom.current().nextInt(10000000, 99999999);
    }

    public static String uniqueCourseName(String prefix) {
        return prefix + " Course " + uniqueSuffix();
    }

    public static String uniqueCourseCode(String prefix) {
        return (prefix + "_" + UUID.randomUUID().toString().substring(0, 6)).toUpperCase();
    }

    public static String defaultTestPassword() {
        return "Test@" + ThreadLocalRandom.current().nextInt(1000, 9999);
    }
}
