package com.java.userservice.mapper;

import com.java.userservice.dto.Dto.CredentialDto;
import com.java.userservice.models.Credential;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CredentialMapper {

    CredentialDto toDto(Credential credential);
}
