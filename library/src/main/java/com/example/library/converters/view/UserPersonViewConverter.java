package com.example.library.converters.view;

import com.example.library.model.dtos.view.UserViewDto;
import com.example.library.model.readers.UserView;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserPersonViewConverter extends AbstractBaseViewConverter<UserView, UserViewDto>{

    UserViewDto convertToDto(UserView userView);
    List<UserViewDto> convertToListDto(List<UserView> userViews);
}