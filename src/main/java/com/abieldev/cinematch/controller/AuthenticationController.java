package com.abieldev.cinematch.controller;

import com.abieldev.cinematch.model.request.AuthenticationRequest;
import com.abieldev.cinematch.service.AuthenticationService;
import com.abieldev.responseutilwithglobalerrorspringjwt.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController
{
    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<?> loginHandler(@Valid @RequestBody AuthenticationRequest request)
    {
        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                HttpStatus.OK.getReasonPhrase(),
                authenticationService.login(request)
        );
    }
}
