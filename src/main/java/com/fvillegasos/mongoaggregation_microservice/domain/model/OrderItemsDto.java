package com.fvillegasos.mongoaggregation_microservice.domain.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OrderItemsDto {

    private final OrderDto order;

    private final List<ItemDto> items;

}
