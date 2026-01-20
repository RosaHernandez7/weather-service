package com.springboot.weather_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${weather.client}")
    private String weatherClient;

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(weatherClient)
                .build();
    }
}

/*
* .baseUrl --> es el uribuilder
* */
