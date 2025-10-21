package com.abieldev.cinematch.service;

import com.abieldev.cinematch.entity.UserEntity;
import com.abieldev.cinematch.entity.UserRole;
import com.abieldev.cinematch.model.request.UserRequest;
import com.abieldev.cinematch.model.response.UserResponse;
import com.abieldev.cinematch.repository.UserRepository;
import com.abieldev.responseutilwithglobalerrorspringjwt.exceptions.ResourceDuplicateException;
import com.abieldev.responseutilwithglobalerrorspringjwt.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class UserService
{
    private final UserRepository userRepository;
    private final PasswordEncoder PasswordEncoder;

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
                .password(PasswordEncoder.encode(request.getPassword()))
                .birthDate(request.getBirthDate())
                .hobbies(request.getHobbies())
                .personality(request.getPersonality())
                .role(UserRole.USER)
                .deleted(false)
                .build();

        return userRepository.saveAndFlush(user);
    }

    public Page<UserEntity> getAllUsers(Integer page, Integer size)
    {
        Specification<UserEntity> activeUser = Specification.allOf(
                UserRepository.getSpecification(false)
        );

        Pageable pageable = PageRequest.of(Math.max(page -1, 0), size);

        return userRepository.findAll(activeUser, pageable);
    }

    public UserEntity getUserById(Long id)
    {
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if(user.getDeleted() == true)
        {
            throw new ResourceNotFoundException("Sorry, the user you are looking for is deleted");
        }

        return user;
    }

    @Transactional(rollbackFor = Exception.class)
    public UserEntity updateUser(Long id, Map<String, Object> payload)
    {
        UserEntity user = getUserById(id);

        payload.forEach((key, value) -> {
            switch (key)
            {
                case "name":
                    user.setName((String) value);
                    break;
                case "birthDate":
                    user.setBirthDate((String) value);
                    break;
                case "password":
                    user.setPassword((String) value);
                    break;
                case "personality":
                    user.setPersonality((String) value);
                    break;
                case "hobbies":
                    user.setHobbies(user.addToHobbies((String) value));
                    break;
                case "role":
                    user.setRole(value == null ? null : UserRole.valueOf((String) value));
                    break;
                default:
                    throw new ResourceNotFoundException("Sorry, the field " + key + " is not supported");
            }
        });

        return userRepository.saveAndFlush(user);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteUser(Long id)
    {
        UserEntity user = getUserById(id);
        user.setDeleted(true);
        userRepository.saveAndFlush(user);
    }

    // TODO : Add movies to user
    @Transactional(rollbackFor = Exception.class)
    public void addMoviesToUser(Long userId, String movieTitles)
    {
        UserEntity user = getUserById(userId);

        user.setMovies(Arrays.stream(movieTitles.split(",")).toList());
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
