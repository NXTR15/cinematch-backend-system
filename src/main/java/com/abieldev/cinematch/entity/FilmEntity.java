package com.abieldev.cinematch.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "films")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class FilmEntity extends BaseEntity
{
    @Column(name = "title", nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "genre")
    private GenreEnum genre;

    @Column(name = "year")
    private Integer year;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "deleted")
    private Boolean deleted;
}
