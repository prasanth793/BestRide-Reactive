package com.service.bestride.controller;

import com.service.bestride.model.Employees;
import com.service.bestride.repo.EmployeeMongoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

import java.time.LocalDate;
import java.time.LocalTime;

@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    private EmployeeMongoRepository employeeMongoRepository;

    @GetMapping(value = "/getAllEmployees", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Employees> getAllEmployees(){

        System.out.println("TestController::getAllEmployees::hitTime::"+LocalTime.now());

        return employeeMongoRepository.findAll()
                .map(employees -> {
                    employees.setJoiningDate(LocalDate.now().plusDays(1).toString());
                    employees.setRecordedTime(LocalTime.now());
                    return employees;
                })
                .subscribeOn(Schedulers.boundedElastic());
    }
}
