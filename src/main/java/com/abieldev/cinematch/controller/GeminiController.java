package com.abieldev.cinematch.controller;

import com.abieldev.cinematch.model.dto.GeminiDTO;
import com.abieldev.cinematch.service.GeminiService;
import com.abieldev.responseutilwithglobalerrorspringjwt.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/gemini")
public class GeminiController
{
    private final GeminiService geminiService;

    @PostMapping("/hi")
    public ResponseEntity<GeminiDTO.Answer> askHandler(@RequestBody @Valid GeminiDTO.Question request)
    {
        String response = geminiService.askingGemini(request.getQuestion());
        return ResponseEntity.ok(GeminiDTO.Answer.builder().answer(response).build());
    }

    @PostMapping("/users/{id}/recommendation")
    public ResponseEntity<?> recommendationHandler(
            @RequestBody @Valid GeminiDTO.Question request,
            @PathVariable Long id)
    {
        GeminiDTO.Answer answer = geminiService.askRecommendation(request.getQuestion(), id);

        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                HttpStatus.OK.getReasonPhrase(),
                answer
        );
    }
}
