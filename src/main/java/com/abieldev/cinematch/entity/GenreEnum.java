package com.abieldev.cinematch.entity;

import lombok.Getter;

public enum GenreEnum
{
    ACTION("Action"),
    COMEDY("Comedy"),
    DRAMA("Drama"),
    FANTASY("Fantasy"),
    HORROR("Horror"),
    ROMANCE("Romance"),
    THRILLER("Thriller");

    @Getter
    private final String displayName;

    GenreEnum(String displayName)
    {
        this.displayName = displayName;
    }
}
