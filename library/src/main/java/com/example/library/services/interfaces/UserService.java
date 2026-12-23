package com.example.library.services.interfaces;

import com.example.library.model.dtos.request.UserRequestDto;
import com.example.library.model.dtos.response.UserResponseDto;
import com.example.library.services.AbstractBaseService;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface UserService extends AbstractBaseService<UserRequestDto, UserResponseDto> {
    UserResponseDto findUserByUsername(String username);
    UserResponseDto findUserByEmail(String email);
    List<UserResponseDto> findAllUsersLimitByTen();
    List<UserResponseDto> userSearchSpecification(UserRequestDto userRequestDto);
    default void fillUserCreatedFields(UserRequestDto userRequestDto) {
        userRequestDto
                .setCreatedDate(LocalDate.now())
                .setCreatedTime(LocalTime.now())
                .setCreatedBy("admin");
    }
}