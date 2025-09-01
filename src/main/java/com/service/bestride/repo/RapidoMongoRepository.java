package com.service.bestride.repo;

import com.service.bestride.model.OlaFares;
import com.service.bestride.model.RapidoFares;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface RapidoMongoRepository extends ReactiveMongoRepository<RapidoFares, Integer>{

    Flux<RapidoFares> findAll();

}


