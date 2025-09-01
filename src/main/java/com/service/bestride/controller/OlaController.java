package com.service.bestride.controller;

import com.service.bestride.client.MapsClient;
import com.service.bestride.data.FareDetails;
import com.service.bestride.model.OlaFares;
import com.service.bestride.repo.OlaMongoRepository;
import com.service.bestride.service.FareCalculatorService;
import com.service.bestride.service.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/ola")
public class OlaController {

    @Autowired
    private MapsClient mapsClient;

    @Autowired
    private FareCalculatorService fareCalculatorService;

    @Autowired
    private OlaMongoRepository olaMongoRepository;

    @Autowired
    private GeminiService geminiService;

    @GetMapping(value = "/getOlaFare", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<FareDetails> getOlaFare(@RequestParam String origin, @RequestParam String destination){

        System.out.println("OlaController::getOlaFare::origin::"+origin);
        System.out.println("OlaController::getOlaFare::destination::"+destination);

       return Mono.zip(geminiService.getPinCode(destination), mapsClient.getDistance(origin, destination))
                .flatMapMany(tuple -> fareCalculatorService.getOlaFare(origin,destination, LocalDateTime.now().getHour(), tuple.getT1(),
                        tuple.getT2().getRows().getFirst().getElements().getFirst().getDistance().getValue()
                        ));
    }

    @GetMapping(value = "/distance")
    public Mono<Double> getDistance(@RequestParam("origin") String origin,
                                     @RequestParam("destination") String destination){
        return mapsClient.getDistance(origin, destination)
                .map(distanceMatrixResponse -> {
                    Double distance = distanceMatrixResponse.getRows().getFirst().getElements().getFirst()
                            .getDistance().getValue();
                    return distance/1000;
                }).log();

    }

    @GetMapping(value = "/getPin/{place}")
    public Mono<Integer> getPincodeByPlace(@PathVariable String place){
        return geminiService.getPinCode(place);
    }


    @GetMapping(value = "/allFares", produces = MediaType.APPLICATION_JSON_VALUE)
    public Flux<OlaFares> getAllFares(){
        return olaMongoRepository.findAll()
                .delayElements(Duration.ofMillis(1000), Schedulers.boundedElastic());
    }

}
