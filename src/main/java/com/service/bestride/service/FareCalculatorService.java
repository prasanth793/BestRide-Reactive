package com.service.bestride.service;

import com.service.bestride.data.FareDetails;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

public interface FareCalculatorService {
    Flux<FareDetails> getOlaFare(String origin, String destination, int currentHour, Integer pincode, Double distance);


    Flux<FareDetails> getUberFare(String origin, String destination, int currentHour, Integer pincode, Double distance);

    Flux<FareDetails> getRapidoFare(String origin, String destination, int currentHour, Integer pincode, Double distance);

}
