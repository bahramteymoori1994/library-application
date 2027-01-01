package com.example.library.converters.view;

import com.example.library.model.dtos.view.RoleViewDto;
import com.example.library.model.readers.RoleView;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoleViewConverter extends AbstractBaseViewConverter<RoleView, RoleViewDto>
{
    RoleViewDto convertToDto(RoleView roleView);
    List<RoleViewDto> convertToListDto(List<RoleView> roleViews);
}
