package com.abieldev.cinematch.seeder;

import com.abieldev.cinematch.entity.UserEntity;
import com.abieldev.cinematch.entity.UserRole;
import com.abieldev.cinematch.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner
{
    private final UserRepository userRepository;
    @Value("${admin.username}")
    private String adminUsername;

    @Value("${admin.password}")
    private String adminPassword;

    @Override
    public void run(String... args) throws Exception {
        if(userRepository.existsByUsername(adminUsername)) return;

        userRepository.saveAndFlush(
                UserEntity.builder()
                        .name("Admin")
                        .birthDate("21-10-2025")
                        .personality("I'm a good guy")
                        .username(adminUsername)
                        .password(adminPassword)
                        .role(UserRole.ADMIN)
                        .deleted(false)
                        .build()
        );

        log.info("Admin created username {} and password {}", adminUsername, adminPassword);
    }
}
