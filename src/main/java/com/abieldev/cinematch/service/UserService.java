package com.abieldev.cinematch.service;

import com.abieldev.cinematch.entity.UserEntity;
import com.abieldev.cinematch.model.request.UserRequest;
import com.abieldev.cinematch.model.response.UserResponse;
import com.abieldev.cinematch.repository.UserRepository;
import com.abieldev.responseutilwithglobalerrorspringjwt.exceptions.ResourceDuplicateException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Calendar;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class UserService
{
    private final UserRepository userRepository;

    @Transactional(rollbackFor = Exception.class)
    public UserEntity addUser(UserRequest request)
    {
        if(userRepository.existsByUsername(request.getUsername()))
        {
            throw new ResourceDuplicateException("User already exists");
        }

        UserEntity user = UserEntity.builder()
                .name(request.getName())
                .username(request.getUsername())
                .password(request.getPassword())
                .birthDate(request.getBirthDate())
                .hobbies(request.getHobbies())
                .personality(request.getPersonality())
                .deleted(false)
                .build();

        return userRepository.saveAndFlush(user);
    }

    public UserResponse userResponse(UserRequest request)
    {

        return UserResponse.builder()
                .id(request.getId())
                .name(request.getName())
                .birthDate(request.getBirthDate())
                .personality(request.getPersonality())
                .hobbies(request.getHobbies())
                .movies(request.getId() != null ? userRepository.findById(request.getId()).get().getMovies() : null)
                .build();
    }
}
