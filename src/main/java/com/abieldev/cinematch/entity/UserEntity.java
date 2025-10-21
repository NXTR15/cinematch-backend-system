package com.abieldev.cinematch.entity;

import com.abieldev.cinematch.model.response.UserResponse;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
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

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private UserRole role;

    @Column(name = "deleted")
    private Boolean deleted;

    // helper: StudentResponse mapper
    public UserResponse toResponse()
    {
        return UserResponse.builder()
                .id(getId())
                .name(getName())
                .birthDate(getBirthDate())
                .personality(getPersonality())
                .hobbies(this.hobbies == null ? null : new ArrayList<>(this.hobbies))
                .movies(this.movies == null ? null : new ArrayList<>(this.movies))
                .build();
    }

    public List<String> addToHobbies(String hobby)
    {
        if(this.hobbies == null)
        {
            this.hobbies = new ArrayList<>();
        }
        this.hobbies.add(hobby);
        return hobbies;
    }
}
