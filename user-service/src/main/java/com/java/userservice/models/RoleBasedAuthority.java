package com.java.userservice.models;

import lombok.Getter;

@Getter
public enum RoleBasedAuthority {
    ROLE_USER("USER"),
    ROLE_ADMIN("ADMIN");

    private final String role;

    private RoleBasedAuthority(String role) {
        this.role = role;
    }
}
