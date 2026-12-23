package com.example.library.converters;

import com.example.library.model.dtos.request.RoleRequestDto;
import com.example.library.model.dtos.response.RoleResponseDto;
import com.example.library.model.entities.Role;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoleConverter extends AbstractConverter<Role, RoleRequestDto, RoleResponseDto>{

    Role convertToEntity(RoleRequestDto roleRequestDto);
    RoleResponseDto convertToDto(Role role);
    List<RoleResponseDto> convertToDtoList(List<Role> roles);
}