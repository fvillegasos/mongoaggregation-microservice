package com.fvillegasos.mongoaggregation_microservice.domain.repository;

import com.fvillegasos.mongoaggregation_microservice.domain.model.UserOrdersDto;

import java.util.UUID;

public interface UsersRepository {

    UserOrdersDto getUserOrdersInformation(final UUID userId);

}
