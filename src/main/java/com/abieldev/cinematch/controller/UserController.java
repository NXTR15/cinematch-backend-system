package com.abieldev.cinematch.controller;

import com.abieldev.cinematch.entity.UserEntity;
import com.abieldev.cinematch.model.request.UserRequest;
import com.abieldev.cinematch.model.response.UserResponse;
import com.abieldev.cinematch.service.UserService;
import com.abieldev.responseutilwithglobalerrorspringjwt.ResponseUtil;
import com.abieldev.responseutilwithglobalerrorspringjwt.model.APIResponse;
import io.swagger.v3.oas.models.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController
{
    private final UserService userService;

    @PostMapping
    public ResponseEntity<?> addUserHandler(@Valid @RequestBody UserRequest request)
    {
        userService.addUser(request);

        return ResponseUtil.buildSingleResponse(
                HttpStatus.CREATED,
                HttpStatus.CREATED.getReasonPhrase(),
                userService.userResponse(request)
        );
    }
}
