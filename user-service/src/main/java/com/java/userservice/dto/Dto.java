package com.java.userservice.dto;

import com.java.userservice.models.RoleBasedAuthority;

public final class Dto {
    private Dto() {
    }

    public record UserDto(

            Integer userId,
            String firstName,
            String lastName,
            String emailAddress,
            String contact,
            CredentialDto credential
    ) {
    }

    public record CredentialDto(
            Integer credentialId,
            String username,
            String password,
            RoleBasedAuthority roleBasedAuthority

    ) {
    }
}
