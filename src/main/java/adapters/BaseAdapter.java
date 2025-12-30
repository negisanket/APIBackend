package adapters;

import io.restassured.response.Response;
import specs.SpecFactory;


import static io.restassured.RestAssured.given;
import static specs.AuthHelper.AuthType.BASIC;

public abstract class BaseAdapter {

    protected Response post(String endpoint, Object body) {
        return given()
                .spec(SpecFactory.getSpec(BASIC))
                .body(body)
                .when()
                .post(endpoint);
    }

    protected Response get(String endpoint) {
        return given()
                .spec(SpecFactory.getSpec(BASIC))
                .when()
                .get(endpoint);
    }

    protected Response delete(String endpoint) {
        return given()
                .spec(SpecFactory.getSpec(BASIC))
                .when()
                .delete(endpoint);
    }
}

