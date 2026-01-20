package com.springboot.weather_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ExternalWeatherDto {
    private double latitude;
    private double longitude;

    @JsonProperty("current_weather")
    private CurrentWeather currentWeather;

    @Data
    public static class CurrentWeather {
        private double temperature;
        private double windspeed;
    }
//    ExternalWeatherDto dto = new ExternalWeatherDto();
//dto.getLatitude(); // 👈 si esto NO marca error, Lombok ya funciona

}


/*
* @Data --> se crean los seterr and getters,
* de esa forma puedo ocupar las propiedades en otras clases
* @JsonProperty --> para mapear nombres de campos de Java a nombres de propiedades JSON diferentes
* **/