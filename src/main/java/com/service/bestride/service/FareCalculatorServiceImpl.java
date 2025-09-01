package com.service.bestride.service;

import com.service.bestride.client.MapsClient;
import com.service.bestride.data.App;
import com.service.bestride.data.FareDetails;
import com.service.bestride.data.TravelMode;
import com.service.bestride.repo.OlaMongoRepository;
import com.service.bestride.repo.RapidoMongoRepository;
import com.service.bestride.repo.UberMongoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Arrays;


@Service
public class FareCalculatorServiceImpl implements FareCalculatorService {

    @Autowired
    private OlaMongoRepository olaMongoRepository;

    @Autowired
    private UberMongoRepository uberMongoRepository;

    @Autowired
    private RapidoMongoRepository rapidoMongoRepository;

    @Autowired
    private GeminiService geminiService;

    @Autowired
    private MapsClient mapsClient;

    @Override
    public Flux<FareDetails> getOlaFare(String origin, String destination, int currentHour, Integer pincode, Double distance) {

        Mono<Integer> pricePerHourMono = olaMongoRepository.findAll().filter(olaFares -> pincode >= olaFares.getPincodeStart() &&
                        pincode <= olaFares.getPincodeEnd())
                .next()
                .map(olaFares -> olaFares.getPriceCalculator().stream()
                        .filter(priceCalculator -> {
                            System.out.println("FareCalculatorServiceImpl::getOlaFare::startTime::" + priceCalculator.getStartTime());
                            System.out.println("FareCalculatorServiceImpl::getOlaFare::endTime::" + priceCalculator.getEndTime());
                            System.out.println("FareCalculatorServiceImpl::getOlaFare::currentHour::" + currentHour);
                            return currentHour >= priceCalculator.getStartTime() &&
                                    currentHour <= priceCalculator.getEndTime();
                        })
                        .findFirst().get().getPrice());

        return pricePerHourMono.flatMapMany(pricePerHour -> Flux.fromStream(Arrays.stream(TravelMode.values())).map(travelMode -> {
            double distanceInKms = distance / 1000;
            System.out.println("FareCalculatorServiceImpl::getOlaFare::travelMode::" + travelMode);
            System.out.println("FareCalculatorServiceImpl::getOlaFare::distance::" + distanceInKms);
            System.out.println("FareCalculatorServiceImpl::getOlaFare::cost per km::" + pricePerHour);
            double finalFare = travelMode.equals(TravelMode.AUTO) ? (distanceInKms * pricePerHour * 0.75) :
                    travelMode.equals(TravelMode.HATCHBACK) ? (distanceInKms * pricePerHour) :
                            travelMode.equals(TravelMode.SEDAN) ? (distanceInKms * pricePerHour * 1.25) :
                                    travelMode.equals(TravelMode.SUV) ? (distanceInKms * pricePerHour * 1.5) :
                                            (distanceInKms * pricePerHour * 0.5);
            return new FareDetails(App.OLA, origin, destination, finalFare, travelMode);

        }));
    }


    @Override
    public Flux<FareDetails> getUberFare(String origin, String destination, int currentHour, Integer pincode, Double distance) {
        Mono<Integer> pricePerHourMono = uberMongoRepository.findAll().filter(uberFares -> pincode >= uberFares.getPincodeStart() &&
                        pincode <= uberFares.getPincodeEnd())
                .next()
                .map(uberFares -> uberFares.getPriceCalculator().stream()
                        .filter(priceCalculator -> {
                            System.out.println("FareCalculatorServiceImpl::getUberFare::startTime::" + priceCalculator.getStartTime());
                            System.out.println("FareCalculatorServiceImpl::getUberFare::endTime::" + priceCalculator.getEndTime());
                            System.out.println("FareCalculatorServiceImpl::getUberFare::currentHour::" + currentHour);
                            return currentHour >= priceCalculator.getStartTime() &&
                                    currentHour <= priceCalculator.getEndTime();
                        })
                        .findFirst().get().getPrice());

        return pricePerHourMono.flatMapMany(pricePerHour -> Flux.fromStream(Arrays.stream(TravelMode.values())).map(travelMode -> {
            double distanceInKms = distance / 1000;
            System.out.println("FareCalculatorServiceImpl::getUberFare::travelMode::" + travelMode);
            System.out.println("FareCalculatorServiceImpl::getUberFare::distance::" + distanceInKms);
            System.out.println("FareCalculatorServiceImpl::getUberFare::cost per km::" + pricePerHour);
            double finalFare = travelMode.equals(TravelMode.AUTO) ? (distanceInKms * pricePerHour * 0.75) :
                    travelMode.equals(TravelMode.HATCHBACK) ? (distanceInKms * pricePerHour) :
                            travelMode.equals(TravelMode.SEDAN) ? (distanceInKms * pricePerHour * 1.25) :
                                    travelMode.equals(TravelMode.SUV) ? (distanceInKms * pricePerHour * 1.5) :
                                            (distanceInKms * pricePerHour * 0.5);
            return new FareDetails(App.UBER, origin, destination, finalFare, travelMode);

        }));
    }

    @Override
    public Flux<FareDetails> getRapidoFare(String origin, String destination, int currentHour, Integer pincode, Double distance) {
        Mono<Integer> pricePerHourMono = rapidoMongoRepository.findAll().filter(rapidoFares -> pincode >= rapidoFares.getPincodeStart() &&
                        pincode <= rapidoFares.getPincodeEnd())
                .next()
                .map(rapidoFares -> rapidoFares.getPriceCalculator().stream()
                        .filter(priceCalculator -> {
                            System.out.println("FareCalculatorServiceImpl::getRapidoFare::startTime::" + priceCalculator.getStartTime());
                            System.out.println("FareCalculatorServiceImpl::getRapidoFare::endTime::" + priceCalculator.getEndTime());
                            System.out.println("FareCalculatorServiceImpl::getRapidoFare::currentHour::" + currentHour);
                            return currentHour >= priceCalculator.getStartTime() &&
                                    currentHour <= priceCalculator.getEndTime();
                        })
                        .findFirst().get().getPrice());

        return pricePerHourMono.flatMapMany(pricePerHour -> Flux.fromStream(Arrays.stream(TravelMode.values())).map(travelMode -> {
            double distanceInKms = distance / 1000;
            System.out.println("FareCalculatorServiceImpl::getRapidoFare::travelMode::" + travelMode);
            System.out.println("FareCalculatorServiceImpl::getRapidoFare::distance::" + distanceInKms);
            System.out.println("FareCalculatorServiceImpl::getRapidoFare::cost per km::" + pricePerHour);
            double finalFare = travelMode.equals(TravelMode.AUTO) ? (distanceInKms * pricePerHour * 0.75) :
                    travelMode.equals(TravelMode.HATCHBACK) ? (distanceInKms * pricePerHour) :
                            travelMode.equals(TravelMode.SEDAN) ? (distanceInKms * pricePerHour * 1.25) :
                                    travelMode.equals(TravelMode.SUV) ? (distanceInKms * pricePerHour * 1.5) :
                                            (distanceInKms * pricePerHour * 0.5);
            return new FareDetails(App.RAPIDO, origin, destination, finalFare, travelMode);

        }));

    }
}
