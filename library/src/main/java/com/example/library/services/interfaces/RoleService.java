package com.example.library.services.interfaces;

import com.example.library.model.dtos.request.RoleRequestDto;
import com.example.library.model.dtos.response.RoleResponseDto;
import com.example.library.services.AbstractBaseService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface RoleService extends AbstractBaseService<RoleRequestDto, RoleResponseDto> {
    List<RoleResponseDto> findAllRolesSpecification(RoleRequestDto roleRequestDto);
    RoleResponseDto findRoleByRoleEnName(String roleEnName);
    RoleResponseDto findRoleByRoleFaName(String roleFaName);
    default void fillRoleCreatedFields(RoleRequestDto roleRequestDto) {
        roleRequestDto
                .setCreatedDate(LocalDate.now())
                .setCreatedTime(LocalTime.now())
                .setCreatedBy("admin");
    }
}