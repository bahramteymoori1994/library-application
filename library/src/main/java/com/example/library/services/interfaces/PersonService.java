package com.example.library.services.interfaces;

import com.example.library.model.dtos.request.PersonRequestDto;
import com.example.library.model.dtos.response.PersonResponseDto;
import com.example.library.services.AbstractBaseService;

public interface PersonService extends AbstractBaseService<PersonRequestDto, PersonResponseDto> {
    PersonResponseDto findPersonByNationalCode(String nationalCode);
    PersonResponseDto findPersonByPhoneNumber(String phoneNumber);
    PersonResponseDto findPersonByPhone(String phone);
}