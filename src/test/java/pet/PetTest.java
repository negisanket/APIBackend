package pet;

import adapters.PetAdapter;
import base.BaseApiTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojos.DTO.CreatePetRequest;
import pojos.VO.PetResponse;
import pojos.factory.PetPayloadFactory;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.testng.Assert.assertEquals;

public class PetTest extends BaseApiTest {

    private final PetAdapter petAdapter = new PetAdapter();

    @Test
    public void createAndGetPet() {

        CreatePetRequest request =
                PetPayloadFactory.createPetWithName("Bruno");

        Response createdPet = petAdapter.createPet(request);

        createdPet.then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schema/pet-schema.json"));

        long petId = createdPet.as(PetResponse.class).getId();

        PetResponse fetchedPetResp =
                petAdapter.getPet(petId).as(PetResponse.class);

        assertEquals(fetchedPetResp.getName(), "Bruno");
        assertEquals(fetchedPetResp.getStatus(), "available");
    }
}
