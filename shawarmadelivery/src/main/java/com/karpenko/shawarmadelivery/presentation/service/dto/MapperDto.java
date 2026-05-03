package com.karpenko.shawarmadelivery.presentation.service.dto;

import com.karpenko.shawarmadelivery.domain.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MapperDto {

    User toEntity(UserDto userDto);

    UserDto toDto(User user);
}
