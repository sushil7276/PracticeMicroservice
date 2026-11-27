package com.java.userservice.repository;

import com.java.userservice.models.Credential;
import com.java.userservice.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CredentialRepository extends JpaRepository<Credential, Integer> {

    Optional<Credential> findByUsername(String username);

    Optional<Credential> findByUsernameAndPassword(String username, String password);
}
