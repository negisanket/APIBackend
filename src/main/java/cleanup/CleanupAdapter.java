package cleanup;

import adapters.BaseAdapter;
import specs.AuthHelper;
import specs.SpecFactory;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

public class CleanupAdapter extends BaseAdapter {

    public void deletePet(Long petId) {
        System.out.println("Deleting Pet ==>"+petId);
        given()
                .spec(SpecFactory.getSpec(AuthHelper.AuthType.BASIC))
                .when()
                .delete("v2/pet/{petId}", petId)
                .then()
                .statusCode(anyOf(is(200), is(404)));
    }

    public void deleteStore(Long storeId) {
        given()
                .spec(SpecFactory.getSpec(AuthHelper.AuthType.BASIC))
                .when()
                .delete("v2/store/{storeId}", storeId)
                .then()
                .statusCode(anyOf(is(200), is(404)));
    }
}
