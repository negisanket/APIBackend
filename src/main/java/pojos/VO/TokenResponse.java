package pojos.VO;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Value;

@Value
public class TokenResponse {

    @JsonProperty("access_token")
    String accessToken;

    @JsonProperty("expires_in")
    long expiresIn;

    @JsonProperty("token_type")
    String tokenType;
}
