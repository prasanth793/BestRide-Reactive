package com.service.bestride.client;

import com.service.bestride.data.DistanceMatrixResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.net.URL;

@Service
public class MapsClient {

    @Autowired
    @Qualifier("maps")
    private WebClient webClient;

    @Autowired
    @Qualifier("mapsrest")
    private RestTemplate restTemplate;



    public Mono<DistanceMatrixResponse> getDistance(String origin, String destination){
       return webClient
               .get()
               .uri("?destinations={destination}&origins={origin}&key=AIzaSyBtisJdlbmInqRoVK4-gj6TqG4ja-q2CIA",destination,origin)
               .retrieve()
               .bodyToMono(DistanceMatrixResponse.class);
    }

    public DistanceMatrixResponse getDistanceRest(String origin, String destination){
        String url = String.format("https://maps.googleapis.com/maps/api/distancematrix/json?destinations=%s&origins=%s&key=AIzaSyBtisJdlbmInqRoVK4-gj6TqG4ja-q2CIA",destination,origin);
        return restTemplate.getForObject(url,DistanceMatrixResponse.class);
    }
}