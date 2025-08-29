package com.fvillegasos.mongoaggregation_microservice.application.usecase;

import com.fvillegasos.mongoaggregation_microservice.domain.model.UserOrdersDto;

import java.util.UUID;

public interface FetchOrdersInfoByUserUseCase {

    UserOrdersDto getInfo(final UUID userId);

}
