package specs;


import io.restassured.RestAssured;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import utils.AppUtils;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public final class OAuthTokenManager {

    private OAuthTokenManager() {}

    private static final ReentrantLock lock = new ReentrantLock();
    private static volatile String token;
    private static volatile Instant expiry = Instant.EPOCH;
    private static final long REFRESH_BEFORE_EXPIRY_SECONDS = 30L;

    public static String getClientCredentialToken() {
        if (token == null || Instant.now().isAfter(expiry.minusSeconds(REFRESH_BEFORE_EXPIRY_SECONDS))) {
            refreshClientCredentialToken();
        }
        return token;
    }

    private static void refreshClientCredentialToken() {
        if (token != null && Instant.now().isBefore(expiry.minusSeconds(REFRESH_BEFORE_EXPIRY_SECONDS))) {
            return; // another thread already refreshed
        }

        lock.lock();
        try {
            if (token != null && Instant.now().isBefore(expiry.minusSeconds(REFRESH_BEFORE_EXPIRY_SECONDS))) {
                return;
            }

            String tokenUrl = AppUtils.getEnvVariable("OAUTH_TOKEN_URL", "http://localhost:8080/oauth/token");
            String clientId = AppUtils.getEnvVariable("OAUTH_CLIENT_ID", "client");
            String clientSecret = AppUtils.getEnvVariable("OAUTH_CLIENT_SECRET", "secret");

            Response resp = RestAssured.given()
                    .auth().preemptive().basic(clientId, clientSecret)
                    .contentType("application/x-www-form-urlencoded")
                    .formParam("grant_type", "client_credentials")
                    .post(tokenUrl);

            if (resp.statusCode() >= 400) {
                throw new IllegalStateException("Failed to obtain OAuth token: " + resp.getStatusLine() + " - " + resp.asString());
            }

            Map<String, Object> body = resp.as(new TypeRef<Map<String, Object>>() {});
            Object accessToken = body.get("access_token");
            Object expiresInObj = body.get("expires_in");

            if (accessToken == null) {
                throw new IllegalStateException("No access_token in token response: " + body);
            }

            token = accessToken.toString();
            long expiresIn = 300L; // default 5 minutes
            if (expiresInObj instanceof Number) {
                expiresIn = ((Number) expiresInObj).longValue();
            } else if (expiresInObj != null) {
                try {
                    expiresIn = Long.parseLong(expiresInObj.toString());
                } catch (NumberFormatException ignored) { }
            }
            expiry = Instant.now().plusSeconds(expiresIn);
        } finally {
            lock.unlock();
        }
    }
}