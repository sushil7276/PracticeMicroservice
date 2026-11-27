package com.java.userservice.repository;

import com.java.userservice.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    boolean existsByCredential_Username(String credentialUsername);

    boolean existsByEmail(String email);
}
