package com.example.library.converters;

import com.example.library.model.dtos.request.PersonRequestDto;
import com.example.library.model.dtos.response.PersonResponseDto;
import com.example.library.model.entities.Person;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PersonConverter extends AbstractConverter<Person, PersonRequestDto, PersonResponseDto>{

}