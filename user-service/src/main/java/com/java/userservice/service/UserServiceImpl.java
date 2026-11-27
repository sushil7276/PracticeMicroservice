package com.java.userservice.service;

import com.java.userservice.dto.Dto.UserDto;
import com.java.userservice.exception.ConflictException;
import com.java.userservice.exception.NotFoundException;
import com.java.userservice.mapper.UserMapper;
import com.java.userservice.models.Credential;
import com.java.userservice.models.RoleBasedAuthority;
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
        credential.setRoleBasedAuthority(RoleBasedAuthority.USER);

        if (userRepository.existsByCredential_Username(credential.getUsername())) {
            throw new ConflictException("Username already exists: " + credential.getUsername());
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new ConflictException("Email already exists: " + user.getEmail());
        }

        // TODO: Implement the encoded password store in DB

        // BiDirectional mapping of User and Credential entities
        credential.setUser(user);
        User dbUser = userRepository.save(user);

        return userMapper.toDto(dbUser);
    }

    @Override
    public UserDto findById(Integer userId) {
        return userMapper.toDto(find(userId));
    }

    @Override
    public UserDto update(Integer userId, UserDto userDto) {
        User user = find(userId);

        if (userDto.credential().username() != null && !userDto.credential().username().equals(user.getCredential().getUsername())) {
            if (userRepository.existsByCredential_Username(userDto.credential().username())) {
                throw new ConflictException("Username already exists: " + userDto.credential().username());
            }
            user.getCredential().setUsername(userDto.credential().username());
        }

        if (userDto.emailAddress() != null && !userDto.emailAddress().equals(user.getEmail())) {
            if (userRepository.existsByEmail(userDto.emailAddress())) {
                throw new ConflictException("Email already exists: " + userDto.emailAddress());
            }
            user.setEmail(userDto.emailAddress());
        }

        if (userDto.credential().password() != null) {
            user.getCredential().setPassword(userDto.credential().password());
        }

        user.setFirstName(userDto.firstName());
        user.setLastName(userDto.lastName());
        user.setPhone(userDto.contact());

        User userDB = userRepository.save(user);

        return userMapper.toDto(userDB);
    }

    private User find(Integer userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + userId));
    }
}
