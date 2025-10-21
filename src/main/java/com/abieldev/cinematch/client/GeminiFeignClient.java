package com.abieldev.cinematch.client;

import com.abieldev.cinematch.config.GeminiFeignConfig;
import com.abieldev.cinematch.model.dto.GeminiDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "gemini-feign-client",
        url = "${external-url}",
        configuration = GeminiFeignConfig.class
)
public interface GeminiFeignClient
{
    @PostMapping("/v1beta/models/gemini-2.5-flash:generateContent")
    GeminiDTO.APIResponse askGemini(@RequestBody GeminiDTO.APIRequest question);
}
