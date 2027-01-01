package com.example.library.converters;

import com.example.library.model.dtos.request.AccessLevelRequestDto;
import com.example.library.model.dtos.response.AccessLevelResponseDto;
import com.example.library.model.entities.AccessLevel;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AccessLevelConverter extends AbstractConverter<AccessLevel, AccessLevelRequestDto, AccessLevelResponseDto> {

    AccessLevel convertToEntity(AccessLevelRequestDto accessLevelRequestDto);
    AccessLevelResponseDto convertToDto(AccessLevel accessLevel);
    List<AccessLevelResponseDto> convertToDtoList(List<AccessLevel> accessLevels);
}