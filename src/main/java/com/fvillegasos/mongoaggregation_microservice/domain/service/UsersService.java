package com.fvillegasos.mongoaggregation_microservice.domain.service;

import com.fvillegasos.mongoaggregation_microservice.application.usecase.FetchOrdersInfoByUserUseCase;
import com.fvillegasos.mongoaggregation_microservice.domain.model.UserOrdersDto;
import com.fvillegasos.mongoaggregation_microservice.domain.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsersService implements FetchOrdersInfoByUserUseCase {

    private final UsersRepository usersRepository;

    @Override
    public UserOrdersDto getInfo(UUID userId) {
        return usersRepository.getUserOrdersInformation(userId);
    }
}
