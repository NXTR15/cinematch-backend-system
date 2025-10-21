package com.abieldev.cinematch.controller;

import com.abieldev.cinematch.model.dto.GeminiDTO;
import com.abieldev.cinematch.service.GeminiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/gemini")
public class GeminiController
{
    private final GeminiService geminiService;

    @PostMapping("/hi")
    public ResponseEntity<GeminiDTO.Answer> askHandler(@RequestBody @Valid GeminiDTO.Question request)
    {
        String response = geminiService.askGemini(request.getQuestion());
        return ResponseEntity.ok(GeminiDTO.Answer.builder().answer(response).build());
    }
}
