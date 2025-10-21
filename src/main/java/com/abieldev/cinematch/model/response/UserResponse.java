package com.abieldev.cinematch.model.response;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class UserResponse
{
    private Long id;
    private String name;
    private LocalDateTime birthDate;
    private String personality;
    private List<String> hobbies;
    private List<String> movies;
}
