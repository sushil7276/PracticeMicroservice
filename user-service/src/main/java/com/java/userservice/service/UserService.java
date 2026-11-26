package com.java.userservice.service;

import com.java.userservice.dto.Dto;

public interface UserService {
    Dto.UserDto save(Dto.UserDto userDto);
    Dto.UserDto findById(Integer userId);
    Dto.UserDto update(Integer userId, Dto.UserDto userDto);
}
