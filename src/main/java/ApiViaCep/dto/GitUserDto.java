package ApiViaCep.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GitUserDto(@JsonProperty("avatar_url") String avatarUrl,
                         String login,
                         @JsonProperty("html_url") String htmlUrl) {
}
