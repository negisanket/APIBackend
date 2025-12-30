package pojos.DTO;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;


import java.util.List;

@Value
@Builder(toBuilder = true)
@Jacksonized
@JsonInclude(JsonInclude.Include.NON_NULL)

public class CreatePetRequest {

    Long id;
    String name;
    String status;
    Category category;
    List<String> photoUrls;
    List<Tag> tags;

    @Value
    @Builder
    @Jacksonized
    public static class Category {
        Long id;
        String name;
    }

    @Value
    @Builder
    @Jacksonized
    public static class Tag {
        Long id;
        String name;
    }
}
