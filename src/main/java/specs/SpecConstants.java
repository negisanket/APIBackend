package specs;

import static utils.AppUtils.getEnvVariable;

public final class SpecConstants {

    private SpecConstants() {}

    public static final String ENVIRONMENT = getEnvVariable("ENVIRONMENT", "dev");
    public static final String STANDARD_URL = getEnvVariable("STANDARD_URL", "https://"
             + "petstore.swagger.io/");
 //   https://petstore.swagger.io/
    public static final String USERNAME = getEnvVariable("USERNAME", "test");
    public static final String PASSWORD = getEnvVariable("PASSWORD", "abc123");
    public static final String API_KEY = getEnvVariable("API_KEY", "API_KEY");



    public static final String BASE_PET ="/pet";

    // ---------- Headers ----------
    public static final String HEADER_ACCEPT = "Accept";
    public static final String HEADER_APP_NAME = "X-App-Name";
    public static final String HEADER_SOURCE = "X-Request-Source";
    public static final String HEADER_CORRELATION_ID = "X-Correlation-Id";
    public static final String HEADER_AUTH = "Authorization";

    // ---------- Timeouts ----------
    public static final int CONNECTION_TIMEOUT = 10_000;
    public static final int SOCKET_TIMEOUT = 10_000;
    public static final int MANAGER_TIMEOUT = 10_000;

    // ---------- App ----------
    public static final String APP_NAME = "pet-api-tests";
    public static final String SOURCE_AUTOMATION = "automation";
}
