package com.karpenko.shawarmadelivery.presentation.service;

import com.karpenko.shawarmadelivery.domain.interractor.UserInterractor;
import com.karpenko.shawarmadelivery.domain.model.User;
import com.karpenko.shawarmadelivery.domain.repo.UserRepo;
import com.karpenko.shawarmadelivery.presentation.service.dto.MapperDto;
import com.karpenko.shawarmadelivery.presentation.service.dto.UserDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class UserService extends UserInterractor{

    private final MapperDto mapperDto;

    public UserService(@Qualifier("URwAL") UserRepo userRepo, MapperDto mapperDto) {
        super(userRepo);
        this.mapperDto = mapperDto;
    }

    public User createUser(UserDto userDto) {
        User user = mapperDto.toEntity(userDto);
        return super.createUser(user);
    }
}
