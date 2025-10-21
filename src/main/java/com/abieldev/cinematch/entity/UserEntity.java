package com.abieldev.cinematch.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.List;

@Entity
@Table(name = "users")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserEntity extends BaseEntity
{
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "birth_date", nullable = false)
    private String birthDate;

    @Column(name = "hobbies")
    private List<String> hobbies;

    @Column(name = "movies")
    private List<String> movies;

    @Column(name = "personality", columnDefinition = "TEXT")
    private String personality;

    @Column(name = "deleted")
    private Boolean deleted;
}
