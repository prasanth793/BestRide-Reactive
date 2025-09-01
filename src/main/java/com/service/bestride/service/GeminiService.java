package com.service.bestride.service;

import reactor.core.publisher.Mono;

public interface GeminiService {
     Mono<Integer> getPinCode(String destination);


//     Integer getRestPincode(String destination);
}
