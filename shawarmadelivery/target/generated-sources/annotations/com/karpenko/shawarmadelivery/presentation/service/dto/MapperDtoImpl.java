package com.karpenko.shawarmadelivery.presentation.service.dto;

import com.karpenko.shawarmadelivery.domain.model.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-04T13:22:52+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Amazon.com Inc.)"
)
@Component
public class MapperDtoImpl implements MapperDto {

    @Override
    public User toEntity(UserDto userDto) {
        if ( userDto == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        String email = null;
        String password = null;
        String telegram = null;
        String phone = null;
        String address = null;

        id = userDto.getId();
        name = userDto.getName();
        email = userDto.getEmail();
        password = userDto.getPassword();
        telegram = userDto.getTelegram();
        phone = userDto.getPhone();
        address = userDto.getAddress();

        User user = new User( id, name, email, password, telegram, phone, address );

        return user;
    }

    @Override
    public UserDto toDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserDto userDto = new UserDto();

        userDto.setId( user.getId() );
        userDto.setName( user.getName() );
        userDto.setEmail( user.getEmail() );
        userDto.setPassword( user.getPassword() );
        userDto.setTelegram( user.getTelegram() );
        userDto.setPhone( user.getPhone() );
        userDto.setAddress( user.getAddress() );

        return userDto;
    }
}
