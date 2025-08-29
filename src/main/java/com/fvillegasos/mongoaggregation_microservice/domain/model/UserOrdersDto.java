package com.fvillegasos.mongoaggregation_microservice.domain.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class UserOrdersDto {

    private final UserDto user;

    private final List<OrderItemsDto> orders;

}
