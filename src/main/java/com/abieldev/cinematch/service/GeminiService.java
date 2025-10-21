package com.abieldev.cinematch.service;

import com.abieldev.cinematch.client.GeminiFeignClient;
import com.abieldev.cinematch.model.dto.GeminiDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GeminiService
{
    private final GeminiFeignClient geminiFeignClient;

    public String askGemini(String question)
    {
        GeminiDTO.APIRequest request = GeminiDTO.APIRequest.builder()
                .listOfContent(
                        List.of(
                                GeminiDTO.Content.builder()
                                        .listOfParts(
                                                List.of(
                                                        GeminiDTO.Part.builder()
                                                                .text(question)
                                                                .build()
                                                )
                                        )
                                        .build()
                        )
                )
                .build();

        GeminiDTO.APIResponse response = geminiFeignClient.askGemini(request);
        return response.getListOfCandidate().getFirst().getContent().getListOfParts().getFirst().getText();
    }
}
