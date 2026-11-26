package com.java.userservice.service;

import com.java.userservice.dto.Dto.UserDto;
import com.java.userservice.mapper.UserMapper;
import com.java.userservice.models.Credential;
import com.java.userservice.models.User;
import com.java.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDto save(UserDto userDto) {



        User user = userMapper.toEntity(userDto);
        Credential credential = user.getCredential();
        // TODO: Implement the encoded password store in DB

        // BiDirectional mapping of User and Credential entities
        credential.setUser(user);
        User dbUser = userRepository.save(user);

        return userMapper.toDto(dbUser);
    }

    @Override
    public UserDto findById(Integer userId) {
        return null;
    }

    @Override
    public UserDto update(Integer userId, UserDto userDto) {
        return null;
    }
}
