package adapters;


import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import specs.AuthHelper;
import specs.SpecFactory;
import specs.TokenCache;

import java.util.Map;

import static io.restassured.RestAssured.given;

public abstract class BaseAdapter {

    protected RequestSpecification givenSpec(AuthHelper.AuthType authType) {

        RequestSpecification spec = SpecFactory.getSpec(authType);

        // Apply OAuth2 token if required
        if (authType == AuthHelper.AuthType.OAUTH_CLIENT_CREDENTIALS) {
            spec.auth().oauth2(TokenCache.getToken());
        }

        return spec;
    }

    protected Response post(String endpoint, Object body, AuthHelper.AuthType authType) {
        return given()
                .spec(givenSpec(authType))
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
    }
    protected Response get(String endpoint,
                           AuthHelper.AuthType authType,
                           Map<String, ?> pathParams) {

        return given()
                .spec(givenSpec(authType))
                .pathParams(pathParams)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    protected Response delete(String endpoint, AuthHelper.AuthType authType, Object... pathParams) {
        return given()
                .spec(givenSpec(authType))
                .when()
                .delete(endpoint, pathParams)
                .then()
                .extract()
                .response();
    }
}
