package com.springboot.weather_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WeatherResponseDto {
    private double temperature;
    private double windspeed;
    private String city;
}
