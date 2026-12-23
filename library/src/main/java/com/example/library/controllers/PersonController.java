package com.example.library.controllers;

import com.example.library.model.dtos.request.PersonRequestDto;
import com.example.library.model.dtos.response.PersonResponseDto;
import com.example.library.services.interfaces.PersonService;
import com.example.library.utils.MethodName;
import com.example.library.utils.ServiceName;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/person/" + ServiceName.PERSON_SERVICE)
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @PostMapping(path = "/" + MethodName.PERSON_SAVE)
    public PersonResponseDto savePerson(@RequestBody PersonRequestDto personRequestDto) throws Exception {
        return personService.save(personRequestDto);
    }

    @PostMapping(path = "/" + MethodName.PERSON_UPDATE)
    public PersonResponseDto updatePerson(@RequestBody PersonRequestDto personRequestDto) throws Exception {
        return personService.update(personRequestDto);
    }

    @PostMapping(path = "/" + MethodName.PERSON_FIND_BY_ID)
    public PersonResponseDto findPersonById(@RequestBody Long id) throws Exception {
        return personService.findById(id);
    }

    @PostMapping(path = "/" + MethodName.PERSON_FIND_ALL)
    public List<PersonResponseDto> findAllPeople() throws Exception {
        return personService.findAll();
    }

    @PostMapping(path = "/" + MethodName.PERSON_FIND_ALL_SPECIFICATION)
    public List<PersonResponseDto> findAllPeopleSpecification(@RequestBody PersonRequestDto personRequestDto){
        return personService.personSearchSpecification(personRequestDto);
    }
}