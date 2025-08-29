package com.fvillegasos.mongoaggregation_microservice.domain.model;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ItemDto {

    private final UUID id;

    private final String name;

    private final String description;

}
