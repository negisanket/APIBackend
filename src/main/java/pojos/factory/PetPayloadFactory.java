package pojos.factory;


import pojos.DTO.CreatePetRequest;

public class PetPayloadFactory {

    public static CreatePetRequest createDefaultPet() {
        return CreatePetRequest.builder()
                .name("Tom")
                .status("available")
                .category(CreatePetRequest.Category.builder()
                        .id(1L)
                        .name("Dogs")
                        .build())
                .build();
    }

    public static CreatePetRequest createPetWithName(String name) {
        return createDefaultPet()
                .toBuilder()
                .name(name)
                .build();
    }
}
