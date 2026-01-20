package com.springboot.weather_service.service;

import com.springboot.weather_service.client.WeatherApiClient;
import com.springboot.weather_service.dto.WeatherResponseDto;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class WeatherService {

    private final WeatherApiClient client;

    public WeatherService(WeatherApiClient client) {
        this.client = client;
    }

    @Cacheable(value = "weather", key = "#lat + '-' + #lon")
    public Mono<WeatherResponseDto> getWeather(double lat, double lon) {
        return client.getWeather(lat, lon)
                .map(ext -> {
                    if (ext.getCurrentWeather() == null) {
                        throw new RuntimeException("No weather data available");
                    }
                    return new WeatherResponseDto(
                            ext.getCurrentWeather().getTemperature(),
                            ext.getCurrentWeather().getWindspeed(),
                            "CDMX"
                    );
                });

    }
}
