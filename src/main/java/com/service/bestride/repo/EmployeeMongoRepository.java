package com.service.bestride.repo;

import com.service.bestride.model.Employees;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface EmployeeMongoRepository extends ReactiveMongoRepository<Employees, String>{
     Flux<Employees> findAll();
}
