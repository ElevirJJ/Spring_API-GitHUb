package ApiViaCep.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GitRespoDto(
        @JsonProperty("name") String nome,
        @JsonProperty("full_name") String fullName


) {
}
