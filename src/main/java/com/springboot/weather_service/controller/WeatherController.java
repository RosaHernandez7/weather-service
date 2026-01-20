package com.springboot.weather_service.controller;

import com.springboot.weather_service.dto.WeatherResponseDto;
import com.springboot.weather_service.service.WeatherService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    @GetMapping
    public Mono<WeatherResponseDto> getWeather(
            @RequestParam double lat,
            @RequestParam double lon) {
        return service.getWeather(lat, lon);
    }
}

/*
* @RequestParam --> se usa para leer parámetros que vienen
* en la petición HTTP, normalmente desde la URL (query params) o desde un formulario.
* @Autowired, no se recomienda ya que complica el testeo de las aplicaciones
* */
