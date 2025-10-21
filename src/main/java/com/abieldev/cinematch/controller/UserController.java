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
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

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

    @GetMapping
    public ResponseEntity<?> getAllHandler(
            @RequestParam(required = false, defaultValue = "0") Integer page,
            @RequestParam(required = false, defaultValue = "5") Integer size
    )
    {
        Page<UserEntity> users = userService.getAllUsers(page, size);
        Page<UserResponse> responses = users.map(UserEntity::toResponse);

        return ResponseUtil.buildPageResponse(
                HttpStatus.OK,
                HttpStatus.OK.getReasonPhrase(),
                responses
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getByIdHander(
            @PathVariable Long id
    )
    {
        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                HttpStatus.OK.getReasonPhrase(),
                userService.getUserById(id)
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable Long id,
            @RequestBody Map<String, Object> payload
    )
    {
        UserEntity user = userService.updateUser(id, payload);

        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                HttpStatus.OK.getReasonPhrase(),
                user.toResponse()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(
            @PathVariable Long id
    )
    {
        userService.deleteUser(id);

        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                HttpStatus.OK.getReasonPhrase(),
                "User deleted with id " + id + " deleted successfully"
        );
    }
}
