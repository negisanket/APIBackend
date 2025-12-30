package adapters;

import cleanup.ResourceTracker;
import cleanup.ResourceType;
import pojos.DTO.CreatePetRequest;
import pojos.VO.PetResponse;
import specs.AuthHelper;
import specs.SpecFactory;

import static io.restassured.RestAssured.given;

public class PetAdapter extends BaseAdapter {

    public PetResponse createPet(CreatePetRequest request) {

        PetResponse response =
                given()
                        .spec(SpecFactory.getSpec(AuthHelper.AuthType.BASIC))
                        .body(request)
                        .when()
                        .post("v2/pet")
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(PetResponse.class);

        // 🔥 TRACK AT CREATION
        ResourceTracker.track(ResourceType.PET, response.getId());
        System.out.println("Capture Id ==>"+ response.getId());
        return response;
    }

    public PetResponse getPet(long petId) {
        return given()
                .spec(SpecFactory.getSpec(AuthHelper.AuthType.BASIC))
                .when()
                .get("v2/pet/{petId}", petId)
                .then()
                .statusCode(200)
                .extract()
                .as(PetResponse.class);
    }
}
