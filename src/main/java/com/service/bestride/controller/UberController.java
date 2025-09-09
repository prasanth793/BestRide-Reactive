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

@RequestMapping("/uber")
@RestController
public class UberController {

    @Autowired
    private FareCalculatorService fareCalculatorService;


    @GetMapping(value = "/getUberFare", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<FareDetails> getUberFare(@RequestParam String origin, @RequestParam String destination,
                                         @RequestParam String pincode, @RequestParam String distance){

        System.out.println("UberController::getUberFare::origin::"+origin);
        System.out.println("UberController::getUberFare::destination::"+destination);
        System.out.println("UberController::getUberFare::pincode::"+pincode);
        System.out.println("UberController::getUberFare::distance::"+distance);

        return fareCalculatorService.getUberFare(origin,destination, LocalDateTime.now().getHour(),
                Integer.parseInt(pincode), Double.parseDouble(distance))
                .delayElements(Duration.ofMillis(new Random().nextInt(300,1000)));
    }
}
