package com.service.bestride.repo;

import com.service.bestride.model.OlaFares;
import com.service.bestride.model.UberFares;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface UberMongoRepository extends ReactiveMongoRepository<UberFares, Integer>{

    Flux<UberFares> findAll();

}


