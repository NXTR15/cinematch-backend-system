package com.abieldev.cinematch.service;

import com.abieldev.cinematch.entity.UserEntity;
import com.abieldev.cinematch.model.request.AuthenticationRequest;
import com.abieldev.cinematch.model.response.AuthenticationResponse;
import com.abieldev.cinematch.security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService
{
    private final JwtProvider jwtProvider;
    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse login(AuthenticationRequest request)
    {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserEntity user = (UserEntity) authentication.getPrincipal();

        String token = jwtProvider.generateToken(user);

        return AuthenticationResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .role(user.getRole().getDisplayName())
                .build();
    }
}
