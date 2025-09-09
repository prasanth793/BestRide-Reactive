package com.service.bestride.controller;

import com.service.bestride.data.FareDetails;
import com.service.bestride.service.FareCalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Random;

@RestController
@RequestMapping("/rapido")
public class RapidoController {

    @Autowired
    private FareCalculatorService fareCalculatorService;

    @GetMapping(value = "/getRapidoFare", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<FareDetails> getRapidoFare(@RequestParam String origin, @RequestParam String destination,
                                           @RequestParam String pincode, @RequestParam String distance) {

        System.out.println("RapidoController::getRapidoFare::origin::"+origin);
        System.out.println("RapidoController::getRapidoFare::destination::"+destination);
        System.out.println("RapidoController::getRapidoFare::pincode::"+pincode);
        System.out.println("RapidoController::getRapidoFare::distance::"+distance);

        return fareCalculatorService.getRapidoFare(origin,destination, LocalDateTime.now().getHour(),
                Integer.parseInt(pincode), Double.parseDouble(distance))
                .delayElements(Duration.ofMillis(new Random().nextInt(200,1000)));

    }
}