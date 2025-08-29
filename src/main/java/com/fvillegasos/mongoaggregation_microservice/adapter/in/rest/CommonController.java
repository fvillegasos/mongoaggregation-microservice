package com.fvillegasos.mongoaggregation_microservice.adapter.in.rest;

import com.fvillegasos.mongoaggregation_microservice.application.usecase.HealthCheck;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/common")
@RequiredArgsConstructor
public class CommonController {

    private final HealthCheck healthCheck;

    @GetMapping("/healthcheck")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok(healthCheck.execute());
    }

}
