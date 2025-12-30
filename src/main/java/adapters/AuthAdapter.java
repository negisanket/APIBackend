package adapters;


import pojos.DTO.TokenRequest;
import pojos.VO.TokenResponse;
import specs.SpecFactory;

import static io.restassured.RestAssured.given;
import static specs.AuthHelper.AuthType.BASIC;

public class AuthAdapter extends BaseAdapter {

    public static TokenResponse fetchOAuthToken() {

        TokenRequest request = TokenRequest.builder()
                .clientId("")
                .clientSecret("")
                .grantType("client_credentials")
                .build();

        return given()
                .spec(SpecFactory.getSpec(BASIC))
                .body(request)
                .when()
                .post("/oauth/token")
                .then()
                .statusCode(200)
                .extract()
                .as(TokenResponse.class);
    }
}
