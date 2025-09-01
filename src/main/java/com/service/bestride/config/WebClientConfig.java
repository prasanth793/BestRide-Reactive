package com.service.bestride.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean("maps")
    public WebClient webClient(){
        return WebClient.builder().baseUrl("https://maps.googleapis.com/maps/api/distancematrix/json")
                .build();
    }

    @Bean("gemini")
    public WebClient WebClient(){
        return WebClient.builder().baseUrl("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent")
                .build();
    }
}
