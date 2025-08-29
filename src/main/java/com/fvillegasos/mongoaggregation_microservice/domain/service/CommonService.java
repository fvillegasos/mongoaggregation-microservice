package com.fvillegasos.mongoaggregation_microservice.domain.service;

import com.fvillegasos.mongoaggregation_microservice.application.usecase.HealthCheckUseCase;
import org.springframework.stereotype.Service;

@Service
public class CommonService implements HealthCheckUseCase {

    @Override
    public String execute() {
        return "Hello world!";
    }

}
