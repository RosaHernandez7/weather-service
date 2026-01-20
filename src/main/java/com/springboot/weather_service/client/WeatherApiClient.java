package com.springboot.weather_service.client;

import com.springboot.weather_service.dto.ExternalWeatherDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

@Slf4j
@Component
public class WeatherApiClient {

    private final WebClient webClient;

    public WeatherApiClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<ExternalWeatherDto> getWeather(double lat, double lon) {
        log.info("Consultando clima para lat={}, lon={}", lat, lon);
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/forecast")
                        .queryParam("latitude", lat)
                        .queryParam("longitude", lon)
                        .queryParam("current_weather", true)
                        .build())
                .retrieve()
                .onStatus(
                        status -> status.is4xxClientError(),
                        response -> {
                            log.info("Error 4xx al consultar API externa");
                            System.out.println("***error 400");
                            return Mono.error(new RuntimeException("Error en parámetros"));
                        }
                )
                .onStatus(
                        status -> status.is5xxServerError(),
                        response -> {
                            log.error("Error 5xx en API externa");
                            System.out.println("***error 500");
                            return Mono.error(new RuntimeException("API externa no disponible"));
                        }
                )
                .bodyToMono(ExternalWeatherDto.class)
                .timeout(Duration.ofSeconds(3))
                .retryWhen(
                        Retry.fixedDelay(2, Duration.ofSeconds(1))
                                .filter(ex -> ex instanceof TimeoutException)
                );
    }
}

/*
*@Component --> Esta clase es un bean y debe ser administrada por el contenedor
* Mono -->  0 o 1 resultado (programación reactiva)
* return webClient.get() --> iniciar una  peticion HTTP GET
* uri --< va a formar la url a consumir, en este caso se forma la
* "https://api.open-meteo.com/v1/forecast?latitude=19.43&longitude=-99.13&current_weather=true"
* .retrieve --> Ejecuta la petición HTTP, Espera una respuesta y Maneja códigos HTTP automáticamente
* bodyToMono --> Convierte el JSON de la respuesta a tu DTO, Mientras el JSON y el DTO coincidan, funciona solo
* */