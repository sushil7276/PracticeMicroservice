package com.java.userservice.service;

import com.java.userservice.dto.Dto;

public interface CredentialService {

    Dto.CredentialDto findByUsername(String username);
    Dto.CredentialDto findByUsernameAndPassword(String username, String password);
}
