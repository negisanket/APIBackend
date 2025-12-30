package pet;

import adapters.PetAdapter;
import base.BaseApiTest;
import org.testng.annotations.Test;
import pojos.DTO.CreatePetRequest;
import pojos.VO.PetResponse;
import pojos.factory.PetPayloadFactory;

import static org.testng.Assert.assertEquals;

public class PetTest extends BaseApiTest {

    private final PetAdapter petAdapter = new PetAdapter();

    @Test
    public void createAndGetPet() {

        CreatePetRequest request =
                PetPayloadFactory.createPetWithName("Bruno");

        PetResponse createdPet = petAdapter.createPet(request);

        PetResponse fetchedPet =
                petAdapter.getPet(createdPet.getId());

        assertEquals(fetchedPet.getName(), "Bruno");
        assertEquals(fetchedPet.getStatus(), "available");
    }
}
