package utils;


public final class AppUtils {

    private AppUtils() {
        throw new UnsupportedOperationException("Cannot instantiate utility class.");
    }

    public static String getEnvVariable(String variable, String defaultValue) {
        String value = System.getenv(variable);
        return (value == null || value.trim().isEmpty()) ? defaultValue : value;
    }
}
