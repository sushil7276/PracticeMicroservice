package com.java.userservice.mapper;

import com.java.userservice.dto.Dto.UserDto;
import com.java.userservice.models.User;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(source = "phone", target = "contact")
    @Mapping(source = "email",target = "emailAddress")
    UserDto toDto(User user);


    @InheritInverseConfiguration
    User toEntity(UserDto userDto);
}
