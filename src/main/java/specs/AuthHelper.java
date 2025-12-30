package specs;

import io.restassured.specification.RequestSpecification;

import static specs.SpecConstants.*;

public final class AuthHelper {

    private AuthHelper() {}

    public enum AuthType {
//        OAUTH_CLIENT_CREDENTIALS,
//        OAUTH_PASSWORD,
        BEARER_TOKEN,
        API_KEY,
        BASIC,
        NONE
    }

    public static RequestSpecification applyAuth(
            RequestSpecification spec,
            AuthType authType
    ) {
        return switch (authType) {
//            case OAUTH_CLIENT_CREDENTIALS -> applyOAuthClientCredentials(spec);
//            case OAUTH_PASSWORD -> applyOAuthPassword(spec);
            case BEARER_TOKEN -> applyBearer(spec);
            case API_KEY -> applyApiKey(spec);
            case BASIC -> applyBasic(spec);
            case NONE -> spec;
        };
    }

    // ---------------- OAuth 2.0 ----------------

//    private static RequestSpecification applyOAuthClientCredentials(
//            RequestSpecification spec
//    ) {
//        String token = OAuthTokenManager.getClientCredentialToken();
//        return spec.auth().oauth2(token);
//    }

//    private static RequestSpecification applyOAuthPassword(
//            RequestSpecification spec
//    ) {
//        String token = OAuthTokenManager.getPasswordGrantToken();
//        return spec.auth().oauth2(token);
//    }

    // ---------------- Simple Auth ----------------

    private static RequestSpecification applyBearer(
            RequestSpecification spec
    ) {
        return spec.header(
                SpecConstants.HEADER_AUTH,
                "Bearer " + TokenCache.getToken()
        );
    }

    private static RequestSpecification applyApiKey(
            RequestSpecification spec
    ) {
        return spec.queryParam("api_key", API_KEY);
    }

    private static RequestSpecification applyBasic(
            RequestSpecification spec
    ) {
        return spec.auth().preemptive()
                .basic(
                        USERNAME,
                        PASSWORD
                );
    }
}