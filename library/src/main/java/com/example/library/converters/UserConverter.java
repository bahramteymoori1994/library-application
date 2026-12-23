package com.example.library.converters;

import com.example.library.model.dtos.request.UserRequestDto;
import com.example.library.model.dtos.response.UserResponseDto;
import com.example.library.model.entities.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserConverter extends AbstractConverter<User, UserRequestDto, UserResponseDto>{

    User convertToEntity(UserRequestDto userRequestDto);
    UserResponseDto convertToDto(User user);
    List<UserResponseDto> convertToDtoList(List<User> users);
}