package com.example.library.services.interfaces;

import com.example.library.model.dtos.request.PersonRequestDto;
import com.example.library.model.dtos.response.PersonResponseDto;
import com.example.library.services.AbstractBaseService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface PersonService extends AbstractBaseService<PersonRequestDto, PersonResponseDto> {
    PersonResponseDto findPersonByNationalCode(String nationalCode);
    PersonResponseDto findPersonByPhoneNumber(String phoneNumber);
    PersonResponseDto findPersonByPhone(String phone);
    List<PersonResponseDto> personSearchSpecification(PersonRequestDto personRequestDto);
    List<PersonResponseDto> findAllPeopleLimitByTen();
    default void fillPersonCreatedFields(PersonRequestDto personRequestDto){
        personRequestDto
                .setCreatedDate(LocalDate.now())
                .setCreatedTime(LocalTime.now())
                .setCreatedBy("admin");
    }
}