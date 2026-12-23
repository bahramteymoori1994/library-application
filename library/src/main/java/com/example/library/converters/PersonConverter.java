package com.example.library.converters;

import com.example.library.model.dtos.request.PersonRequestDto;
import com.example.library.model.dtos.response.PersonResponseDto;
import com.example.library.model.entities.Person;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonConverter extends AbstractConverter<Person, PersonRequestDto, PersonResponseDto>{

    Person convertToEntity(PersonRequestDto personRequestDto);
    PersonResponseDto convertToDto(Person person);
    List<PersonResponseDto> convertToDtoList(List<Person> people);
}