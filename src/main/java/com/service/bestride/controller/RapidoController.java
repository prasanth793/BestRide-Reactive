package com.service.bestride.controller;

import com.service.bestride.client.MapsClient;
import com.service.bestride.data.FareDetails;
import com.service.bestride.service.FareCalculatorService;
import com.service.bestride.service.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/rapido")
public class RapidoController {

    @Autowired
    private FareCalculatorService fareCalculatorService;

    @Autowired
    private GeminiService geminiService;

    @Autowired
    private MapsClient mapsClient;
    @GetMapping(value = "/getRapidoFare", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<FareDetails> getRapidoFare(@RequestParam String origin, @RequestParam String destination) {
        System.out.println("OlaController::getOlaFare::origin::"+origin);
        System.out.println("OlaController::getOlaFare::destination::"+destination);

        return Mono.zip(geminiService.getPinCode(destination), mapsClient.getDistance(origin, destination))
                .flatMapMany(tuple -> fareCalculatorService.getRapidoFare(origin,destination, LocalDateTime.now().getHour(), tuple.getT1(),
                        tuple.getT2().getRows().getFirst().getElements().getFirst().getDistance().getValue()
                ));

    }
}