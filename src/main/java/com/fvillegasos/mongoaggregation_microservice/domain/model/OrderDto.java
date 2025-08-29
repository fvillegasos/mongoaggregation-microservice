package com.fvillegasos.mongoaggregation_microservice.domain.model;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Data
@Builder
public class OrderDto {

    private final UUID id;

    private final UUID userId;

    private final List<UUID> itemIds;

    private final OrderStatusEnum status;

    public enum OrderStatusEnum {
        RECEIVED,
        PREPARING,
        ON_TRANSIT,
        PICKED_BY_COURIER,
        COMPLETED,
        CANCELLED
    }

}
