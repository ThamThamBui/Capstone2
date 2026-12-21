package config;

import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

/**
 * Loads configuration from config.properties with system property (-D) and
 * environment variable overrides.
 */
public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (inputStream == null) {
                throw new IllegalStateException("config.properties not found on classpath");
            }
            PROPERTIES.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    private ConfigReader() {
    }

    /**
     * Resolves a config value in order: Java system property (-Dkey),
     * uppercase snake-case environment variable, then config.properties.
     */
    public static String getProperty(String key) {
        String sysProp = System.getProperty(key);
        if (sysProp != null && !sysProp.trim().isEmpty()) {
            return sysProp.trim();
        }
        String envKey = toEnvKey(key);
        String envVal = System.getenv(envKey);
        if (envVal != null && !envVal.trim().isEmpty()) {
            return envVal.trim();
        }
        String fileVal = PROPERTIES.getProperty(key);
        return fileVal != null ? fileVal.trim() : null;
    }

    public static String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return (value == null || value.isEmpty()) ? defaultValue : value;
    }

    public static String getEnv(String envKey) {
        String val = System.getenv(envKey);
        return (val != null && !val.trim().isEmpty()) ? val.trim() : null;
    }

    public static String getBaseUrl() {
        return getProperty("baseUrl", "https://demo2.cybersoft.edu.vn").replaceAll("/+$", "");
    }

    public static String getBrowser() {
        return getProperty("browser", "chrome").toLowerCase(Locale.ROOT);
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless", "false"));
    }

    public static int getTimeoutSeconds() {
        return Integer.parseInt(getProperty("timeout", "15"));
    }

    private static String toEnvKey(String key) {
        return key.replaceAll("([a-z])([A-Z])", "$1_$2")
                .replace('.', '_')
                .toUpperCase(Locale.ROOT);
    }
}
