package com.example.library.services.view;

import com.example.library.model.dtos.view.RoleViewDto;

import java.util.List;

public interface RoleViewService {
    List<RoleViewDto> findAll();
    List<RoleViewDto> findAllRolesSpecification(RoleViewDto roleViewDto);
}