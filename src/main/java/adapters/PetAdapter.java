package adapters;

import cleanup.ResourceTracker;
import cleanup.ResourceType;
import io.restassured.response.Response;
import pojos.DTO.CreatePetRequest;
import pojos.VO.PetResponse;
import specs.AuthHelper;


import java.util.Map;

import static io.restassured.RestAssured.given;
import static specs.SpecConstants.BASE_PET;

public class PetAdapter extends BaseAdapter {

    public Response createPet(CreatePetRequest request) {

        Response response =
                post(BASE_PET, request, AuthHelper.AuthType.BASIC);

        // Track immediately on creation
        long petId = response.as(PetResponse.class).getId();
        ResourceTracker.track(ResourceType.PET, petId);

        return response;
    }

    public Response getPet(long petId) {
        return get("/pet/{petId}",
                AuthHelper.AuthType.BASIC,
                Map.of("petId", petId));
    }
}