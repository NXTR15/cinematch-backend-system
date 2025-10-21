package com.abieldev.cinematch.model.response;

import com.abieldev.cinematch.entity.GenreEnum;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class FilmResponse
{
    private Long id;
    private String title;
    private GenreEnum genre;
    private Integer year;
}
