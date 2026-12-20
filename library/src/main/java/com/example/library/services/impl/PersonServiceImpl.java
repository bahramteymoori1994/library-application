package com.example.library.services.impl;

import com.example.library.converters.PersonConverter;
import com.example.library.exceptions.CheckUniqueFieldsException;
import com.example.library.model.dtos.request.PersonRequestDto;
import com.example.library.model.dtos.response.PersonResponseDto;
import com.example.library.model.entities.Person;
import com.example.library.model.readers.ReferenceValueViewTable;
import com.example.library.repositories.PersonRepository;
import com.example.library.services.interfaces.PersonService;
import com.example.library.utils.ReferenceValueReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class PersonServiceImpl implements PersonService {
    private final PersonRepository personRepository;
    private final PersonConverter personConverter;
    private final ReferenceValueReader referenceValueReader;
    private final Logger LOGGER = LoggerFactory.getLogger(PersonServiceImpl.class);

    public PersonServiceImpl(PersonRepository personRepository, PersonConverter personConverter, ReferenceValueReader referenceValueReader) {
        this.personRepository = personRepository;
        this.personConverter = personConverter;
        this.referenceValueReader = referenceValueReader;
    }

    @Override
    public PersonResponseDto save(PersonRequestDto personRequestDto) throws Exception {
        try{
            PersonResponseDto personResponseDto = new PersonResponseDto();

            if( personRequestDto != null ){
                fillPersonCreatedFields(personRequestDto);
                checkValidValuesFromReferenceValueViewTable(personRequestDto);
                checkPersonUniqueFieldsBeforeSave(personRequestDto);

                Person person = personConverter.convertToEntity(personRequestDto);
                Person personSaved = personRepository.save(person);
                LOGGER.info("Person saved successfully");

                personResponseDto = personConverter.convertToDto(personSaved);
            }
            return personResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public PersonResponseDto update(PersonRequestDto personRequestDto) throws Exception {
        try{
            PersonResponseDto personResponseDto = new PersonResponseDto();

            if( personRequestDto != null ){
                fillPersonCreatedFields(personRequestDto);
                checkValidValuesFromReferenceValueViewTable(personRequestDto);
                checkPersonUniqueFieldsBeforeSave(personRequestDto);

                Person person = personConverter.convertToEntity(personRequestDto);
                Person personUpdated = personRepository.save(person);
                LOGGER.info("Person updated successfully");

                personResponseDto = personConverter.convertToDto(personUpdated);
            }
            return personResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public PersonResponseDto findById(Long id) {
        try{
            PersonResponseDto personResponseDto = new PersonResponseDto();

            if( id != null ){
                Person findPersonById = personRepository.findById(id).orElse(null);

                if( findPersonById != null ){
                    personResponseDto = personConverter.convertToDto(findPersonById);
                }
            }
            return personResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public List<PersonResponseDto> findAll() {
        List<Person> findAllPeople = personRepository.findAll();
        return personConverter.convertToDtoList(findAllPeople);
    }

    @Override
    public PersonResponseDto findPersonByNationalCode(String nationalCode) {
        try{
            PersonResponseDto personResponseDto = new PersonResponseDto();

            if( StringUtils.hasText(nationalCode) ){
                Person findPersonByNationalCode = personRepository.findPersonByNationalCode(nationalCode);
                LOGGER.info("Find person by NationalCode successfully");
                personResponseDto = personConverter.convertToDto(findPersonByNationalCode);
            }
            return personResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public PersonResponseDto findPersonByPhoneNumber(String phoneNumber) {
        try{
            PersonResponseDto personResponseDto = new PersonResponseDto();

            if( StringUtils.hasText(phoneNumber) ){
                Person findPersonByPhoneNumber = personRepository.findPersonByPhoneNumber(phoneNumber);
                LOGGER.info("Find person by Phone Number successfully");
                personResponseDto = personConverter.convertToDto(findPersonByPhoneNumber);
            }
            return personResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public PersonResponseDto findPersonByPhone(String phone) {
        try{
            PersonResponseDto personResponseDto = new PersonResponseDto();

            if( StringUtils.hasText(phone) ){
                Person findPersonByPhoneNumber = personRepository.findPersonByPhone(phone);
                LOGGER.info("Find person by Phone Number successfully");
                personResponseDto = personConverter.convertToDto(findPersonByPhoneNumber);
            }
            return personResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    private void fillPersonCreatedFields(PersonRequestDto personRequestDto){
        personRequestDto
                .setCreatedDate(LocalDate.now())
                .setCreatedTime(LocalTime.now())
                .setCreatedBy("admin");
    }

    private void checkPersonUniqueFieldsBeforeSave(PersonRequestDto personRequestDto){
        String nationalCode = findPersonByNationalCode(personRequestDto.getNationalCode()).getNationalCode();
        String phone = findPersonByPhone(personRequestDto.getPhone()).getPhone();
        String phoneNumber = findPersonByPhoneNumber(personRequestDto.getPhoneNumber()).getPhoneNumber();

        if( personRequestDto.getNationalCode().equals(nationalCode) ){
            throw new CheckUniqueFieldsException(Person.class, "NationalCode");
        }
        if( personRequestDto.getPhoneNumber().equals(phoneNumber) ){
            throw new CheckUniqueFieldsException(Person.class, "PhoneNumber");
        }
        if( StringUtils.hasText(personRequestDto.getPhone()) ){
            if( personRequestDto.getPhone().equals(phone) ){
                throw new CheckUniqueFieldsException(Person.class, "Phone");
            }
        }
    }

    private boolean checkValidValuesFromReferenceValueViewTable(PersonRequestDto personRequestDto) throws Exception {
        boolean valid = false;
        Byte gender = personRequestDto.getGender();
        Byte marriageStatus = personRequestDto.getMarriageStatus();
        Byte militaryServiceStatus = personRequestDto.getMilitaryServiceStatus();

        if( checkGender(gender) ){
            valid = true;
        }
        if( checkMarriageStatus(marriageStatus) ){
            valid = true;
        }
        if( checkMilitaryServiceStatus(militaryServiceStatus) ){
            valid = true;
        }
        return valid;
    }

    private boolean checkGender(Byte gender) throws Exception {
        boolean validGender = false;
        List<ReferenceValueViewTable> genderGroup = referenceValueReader.getGenderFromReader();

        for (ReferenceValueViewTable referenceValueViewTable : genderGroup) {
            if( gender.equals(referenceValueViewTable.getValueIndex()) ){
                validGender = true;
                return validGender;
            }
        }
        return validGender;
    }

    private boolean checkMarriageStatus(Byte marriageStatus) throws Exception {
        boolean validMarriageStatus = false;
        List<ReferenceValueViewTable> marriageStatusGroup = referenceValueReader.getMarriageStatusFromReader();

        for (ReferenceValueViewTable referenceValueViewTable : marriageStatusGroup) {
            if( marriageStatus.equals(referenceValueViewTable.getValueIndex()) ){
                validMarriageStatus = true;
                return validMarriageStatus;
            }
        }
        return validMarriageStatus;
    }

    private boolean checkMilitaryServiceStatus(Byte militaryServiceStatus) throws Exception {
        boolean validMilitaryServiceStatus = false;
        List<ReferenceValueViewTable> militaryServiceStatusGroup = referenceValueReader.getMilitaryServiceStatusFromReader();

        for (ReferenceValueViewTable referenceValueViewTable : militaryServiceStatusGroup) {
            if( militaryServiceStatus.equals(referenceValueViewTable.getValueIndex()) ){
                validMilitaryServiceStatus = true;
                return validMilitaryServiceStatus;
            }
        }
        return validMilitaryServiceStatus;
    }

    private boolean checkYesNoStatus(Byte yesNoStatus) throws Exception {
        boolean validYesNoStatus = false;
        List<ReferenceValueViewTable> yesNoStatusGroup = referenceValueReader.getYesNoStatusFromReader();

        for (ReferenceValueViewTable referenceValueViewTable : yesNoStatusGroup) {
            if( yesNoStatus.equals(referenceValueViewTable.getValueIndex()) ){
                validYesNoStatus = true;
                return validYesNoStatus;
            }
        }
        return validYesNoStatus;
    }
}