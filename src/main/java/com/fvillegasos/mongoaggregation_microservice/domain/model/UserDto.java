package com.fvillegasos.mongoaggregation_microservice.domain.model;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class UserDto {

    private final UUID id;

    private final String username;

    private final String name;

    private final String lastname;

}
