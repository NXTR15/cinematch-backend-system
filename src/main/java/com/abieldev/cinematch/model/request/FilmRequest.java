package com.abieldev.cinematch.model.request;

import com.abieldev.cinematch.entity.GenreEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class FilmRequest
{
    private Long id;

    @NotBlank
    private String title;

    private GenreEnum genre;

    private Integer year;

    private String description;
}
