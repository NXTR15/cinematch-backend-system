package com.abieldev.cinematch.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

// Inner Class
public class GeminiDTO
{
    /**
     * Question and Answer template for HTTP Request
     */
    @Data
    @NoArgsConstructor @AllArgsConstructor
    @Builder
    public static class Question
    {
        @NotBlank
        private String question;
    }

    @Data
    @NoArgsConstructor @AllArgsConstructor
    @Builder
    public static class Answer
    {
        @NotBlank
        private String answer;
        private String modelVersion;
        private String responseId;
    }

    /**
     * Nested Class for handling Request and Response
     * Every variable or fields need to be the same like Gemini API payload
     * Else Gemini can't be called
     */
    @Data
    @NoArgsConstructor @AllArgsConstructor
    @Builder
    public static class APIRequest
    {
        /**
         * Set JSON Property naming to contents
         * Because payload of Gemini named contents
         */
        @JsonProperty("contents")
        private List<Content> listOfContent;
    }

    @Data
    @NoArgsConstructor @AllArgsConstructor
    @Builder
    public static class APIResponse
    {
        /**
         * Set JSON Property naming to candidates
         * Because payload of Gemini named candidates
         */
        @JsonProperty("candidates")
        private List<Candidate> listOfCandidate;
    }

    @Data
    @NoArgsConstructor @AllArgsConstructor
    @Builder
    public static class Candidate
    {
        private Content content;
    }

    @Data
    @NoArgsConstructor @AllArgsConstructor
    @Builder
    public static class Content
    {
        /**
         * Set JSON Property naming to parts
         * Because payload of Gemini named parts
         */
        @JsonProperty("parts")
        private List<Part> listOfParts;
    }

    @Data
    @NoArgsConstructor @AllArgsConstructor
    @Builder
    public static class Part
    {
        private String text;
    }
}
