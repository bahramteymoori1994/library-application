package com.example.library.services.interfaces;

import com.example.library.model.dtos.request.AccessLevelRequestDto;
import com.example.library.model.dtos.response.AccessLevelResponseDto;
import com.example.library.services.AbstractBaseService;

import java.time.LocalDate;
import java.time.LocalTime;

public interface AccessLevelService extends AbstractBaseService<AccessLevelRequestDto, AccessLevelResponseDto> {
    AccessLevelResponseDto findAccessLevelByAccessLevelTitle(String accessLevelTitle);
    default void fillAccessLevelCreatedFields(AccessLevelRequestDto accessLevelRequestDto){
        accessLevelRequestDto
                .setCreatedDate(LocalDate.now())
                .setCreatedTime(LocalTime.now())
                .setCreatedBy("admin");
    }
}