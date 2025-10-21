package com.abieldev.cinematch.config;

import feign.Logger;
import feign.RequestInterceptor;
import okhttp3.OkHttp;
import okhttp3.OkHttpClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class GeminiFeignConfig
{
    @Bean
    public OkHttpClient okHttpClient(@Value("${external-url}") String geminiUrl)
    {
        return new OkHttpClient.Builder()
                .connectTimeout(Duration.ofSeconds(60))
                .readTimeout(Duration.ofSeconds(60))
                .writeTimeout(Duration.ofSeconds(60))
                .build();
    }

    @Bean
    public Logger.Level feignLoggerLevel()
    {
        return Logger.Level.BASIC;
    }

    @Bean
    public RequestInterceptor interceptor(@Value("${external-api-key}") String apiKey)
    {
        return requestTemplate -> {
            requestTemplate.header("X-goog-api-Key", apiKey);
            requestTemplate.header("Content-Type", "application/json");
            requestTemplate.header("Accept", "application/json");
        };
    }
}
