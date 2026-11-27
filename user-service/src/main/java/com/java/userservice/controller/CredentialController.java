package com.java.userservice.controller;

import com.java.userservice.dto.Dto;
import com.java.userservice.service.CredentialService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/credentials")
public class CredentialController {

    private final CredentialService credentialService;

    @GetMapping("/username/{username}")
    public ResponseEntity<Dto.CredentialDto> getCredentialByUsername(@PathVariable String username) {
        log.info("Received request to get credential by username: {}", username);
        Dto.CredentialDto byUsername = credentialService.findByUsername(username);
        return ResponseEntity.ok(byUsername);
    }

    @GetMapping("/login")
    public ResponseEntity<Dto.CredentialDto> getCredentialByUsernameAndPassword(@RequestParam String username, @RequestParam String password) {
        log.info("Received request to get credential by username: {}", username);
        Dto.CredentialDto credential = credentialService.findByUsernameAndPassword(username, password);
        return ResponseEntity.ok(credential);
    }
}
