package specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.UUID;

import static specs.SpecConstants.ENVIRONMENT;
import static specs.SpecConstants.STANDARD_URL;

public final class SpecFactory {

    private SpecFactory() {
        // prevent instantiation
    }

    /**
     * Base spec used by all APIs (NO auth here)
     */
    private static RequestSpecification baseSpec() {

        RequestSpecBuilder builder = new RequestSpecBuilder();

        // ---------- Base URI ----------
        builder.setBaseUri(STANDARD_URL);
        builder.setBasePath("/v2");

        // ---------- Content Negotiation ----------
        builder.setContentType(ContentType.JSON);
        builder.addHeader("Accept", ContentType.JSON.toString());

        // ---------- Common Headers ----------
        builder.addHeader("X-App-Name", "pet-api-tests");
        builder.addHeader("X-Request-Source", "automation");

        // ---------- Timeouts ----------
        builder.setConfig(RestAssuredConfig.config()
                .httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", 10000)
                        .setParam("http.socket.timeout", 10000)
                        .setParam("http.connection-manager.timeout", 10000)
                )
        );

        // ---------- HTTPS ----------
        builder.setRelaxedHTTPSValidation();

        // ---------- Logging ----------
        if (ENVIRONMENT.equalsIgnoreCase("dev") || ENVIRONMENT.equalsIgnoreCase("dev")) {
            builder.addFilter(new RequestLoggingFilter());
            builder.addFilter(new ResponseLoggingFilter());
        }

        // ---------- Correlation ID ----------
        builder.addFilter((req, res, ctx) -> {
            req.header("X-Correlation-Id", UUID.randomUUID().toString());
            return ctx.next(req, res);
        });

        return builder.build();
    }

    /**
     * Public entry point used by adapters
     */
    public static RequestSpecification getSpec(AuthHelper.AuthType authType) {
        return AuthHelper.applyAuth(baseSpec(), authType);
    }
}
