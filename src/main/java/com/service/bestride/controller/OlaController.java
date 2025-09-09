package com.service.bestride.controller;

import com.service.bestride.data.FareDetails;
import com.service.bestride.model.OlaFares;
import com.service.bestride.repo.OlaMongoRepository;
import com.service.bestride.service.FareCalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Random;

@RestController
@RequestMapping("/ola")
public class OlaController {


    @Autowired
    private FareCalculatorService fareCalculatorService;

    @Autowired
    private OlaMongoRepository olaMongoRepository;

    @GetMapping(value = "/getOlaFare", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<FareDetails> getOlaFare(@RequestParam String origin, @RequestParam String destination,
                                        @RequestParam String pincode, @RequestParam String distance){

        System.out.println("OlaController::getOlaFare::origin::"+origin);
        System.out.println("OlaController::getOlaFare::destination::"+destination);
        System.out.println("OlaController::getOlaFare::pincode::"+pincode);
        System.out.println("OlaController::getOlaFare::distance::"+distance);

        return fareCalculatorService.getOlaFare(origin,destination, LocalDateTime.now().getHour(),
                Integer.parseInt(pincode), Double.parseDouble(distance))
                .delayElements(Duration.ofMillis(new Random().nextInt(200,500)));

    }


    @GetMapping(value = "/allFares", produces = MediaType.APPLICATION_JSON_VALUE)
    public Flux<OlaFares> getAllFares(){
        return olaMongoRepository.findAll()
                .delayElements(Duration.ofMillis(1000), Schedulers.boundedElastic());
    }

}
