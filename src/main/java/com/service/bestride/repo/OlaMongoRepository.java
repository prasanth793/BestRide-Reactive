package com.service.bestride.repo;

import com.service.bestride.model.OlaFares;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface OlaMongoRepository extends ReactiveMongoRepository<OlaFares, Integer>{

    Flux<OlaFares> findAll();

}


