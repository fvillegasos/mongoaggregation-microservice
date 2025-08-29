package com.fvillegasos.mongoaggregation_microservice.adapter.in.rest;

import com.fvillegasos.mongoaggregation_microservice.domain.model.UserOrdersDto;
import com.fvillegasos.mongoaggregation_microservice.domain.service.UsersService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UsersController {

    private final UsersService usersService;

    @GetMapping("/{userId}/orders")
    ResponseEntity<UserOrdersDto> getAllUserOrdersInformation(@NonNull @PathVariable("userId") final UUID userId) {
        return ResponseEntity.ok(usersService.getInfo(userId));
    }

}
