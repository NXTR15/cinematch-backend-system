package com.abieldev.cinematch.model.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthenticationResponse
{
    private String username;
    private String role;
    private String accessToken;
    private String refreshToken;
    private String tokenType;
    private Long tokenExpiresIn;
}
