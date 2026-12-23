package com.example.library.services.view;

import com.example.library.model.dtos.view.UserViewDto;

import java.util.List;

public interface UserPersonViewService {
    List<UserViewDto> userSearchSpecification(UserViewDto userViewDto);
    List<UserViewDto> findAll();
}