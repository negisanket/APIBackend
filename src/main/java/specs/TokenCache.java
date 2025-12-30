package specs;


import adapters.AuthAdapter;
import pojos.VO.TokenResponse;

import java.time.Instant;
import java.util.concurrent.locks.ReentrantLock;

public final class TokenCache {

    private static String accessToken;
    private static Instant expiryTime;

    private static final ReentrantLock lock = new ReentrantLock();

    private TokenCache() {
        // prevent instantiation
    }

    public static String getToken() {

        if (isTokenValid()) {
            return accessToken;
        }

        lock.lock();
        try {
            // double-check after acquiring lock
            if (isTokenValid()) {
                return accessToken;
            }

            refreshToken();
            return accessToken;

        } finally {
            lock.unlock();
        }
    }

    private static boolean isTokenValid() {
        return accessToken != null
                && expiryTime != null
                && Instant.now().isBefore(expiryTime.minusSeconds(30));
    }

    private static void refreshToken() {

        TokenResponse tokenResponse = AuthAdapter.fetchOAuthToken();

        accessToken = tokenResponse.getAccessToken();
        expiryTime = Instant.now().plusSeconds(tokenResponse.getExpiresIn());

    }

    public static void clear() {
        accessToken = null;
        expiryTime = null;
    }
}
