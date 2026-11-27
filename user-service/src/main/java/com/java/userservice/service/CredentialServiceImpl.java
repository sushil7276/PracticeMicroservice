package com.java.userservice.service;

import com.java.userservice.dto.Dto;
import com.java.userservice.exception.NotFoundException;
import com.java.userservice.mapper.CredentialMapper;
import com.java.userservice.repository.CredentialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CredentialServiceImpl implements CredentialService {

    private final CredentialRepository credentialRepository;
    private final CredentialMapper credentialMapper;

    @Override
    public Dto.CredentialDto findByUsername(String username) {
        return credentialRepository.findByUsername(username)
                .map(credentialMapper::toDto)
                .orElseThrow(() -> new NotFoundException("Credential not found with username: " + username));

    }

    @Override
    public Dto.CredentialDto findByUsernameAndPassword(String username, String password) {
        return credentialRepository.findByUsernameAndPassword(username, password)
                .map(credentialMapper::toDto)
                .orElseThrow(() -> new NotFoundException("Credential not found with username and password"));
    }
}
