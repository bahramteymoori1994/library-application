package com.example.library.services.impl;

import com.example.library.converters.PersonConverter;
import com.example.library.exceptions.CheckUniqueFieldsException;
import com.example.library.exceptions.IdNotFoundException;
import com.example.library.exceptions.InputNullException;
import com.example.library.exceptions.ReferenceNameNotFoundException;
import com.example.library.model.dtos.request.PersonRequestDto;
import com.example.library.model.dtos.response.PersonResponseDto;
import com.example.library.model.entities.Person;
import com.example.library.model.readers.ReferenceValueViewTable;
import com.example.library.repositories.PersonRepository;
import com.example.library.services.interfaces.PersonService;
import com.example.library.utils.ReferenceValueReader;
import jakarta.persistence.criteria.Predicate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

@Service
public class PersonServiceImpl implements PersonService {
    private final PersonRepository personRepository;
    private final PersonConverter personConverter;
    private final ReferenceValueReader referenceValueReader;
    private final ResourceBundle RESOURCE_BUNDLE = ResourceBundle.getBundle("resourceBundle");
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
                checkPersonUniqueFieldsBeforeSave(personRequestDto);
                validateValuesFromReader(personRequestDto);

                Person person = personConverter.convertToEntity(personRequestDto);
                Person personSaved = personRepository.save(person);
                LOGGER.info(RESOURCE_BUNDLE.getString("person_saved_successfully"));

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
                validateValuesFromReader(personRequestDto);

                Person person = personConverter.convertToEntity(personRequestDto);
                Person personUpdated = personRepository.save(person);
                LOGGER.info(RESOURCE_BUNDLE.getString("person_updated_successfully"));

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
                else{
                    throw new IdNotFoundException(Person.class, RESOURCE_BUNDLE.getString("person_id_not_found"));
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

    private void checkPersonUniqueFieldsBeforeSave(PersonRequestDto personRequestDto){
        if( personRequestDto != null ){
            PersonResponseDto nationalCodeResponse = findPersonByNationalCode(personRequestDto.getNationalCode());
            PersonResponseDto phoneNumberResponse = findPersonByPhoneNumber(personRequestDto.getPhoneNumber());
            PersonResponseDto phoneResponse = findPersonByPhone(personRequestDto.getPhone());

            if( nationalCodeResponse != null ){
                String nationalCode = findPersonByNationalCode(personRequestDto.getNationalCode()).getNationalCode();

                if( personRequestDto.getNationalCode().equals(nationalCode) ){
                    throw new CheckUniqueFieldsException(Person.class, RESOURCE_BUNDLE.getString("national_code_exists"));
                }
            }
            if( phoneNumberResponse != null ){
                String phoneNumber = findPersonByPhoneNumber(personRequestDto.getPhoneNumber()).getPhoneNumber();

                if( personRequestDto.getPhoneNumber().equals(phoneNumber) ){
                    throw new CheckUniqueFieldsException(Person.class, RESOURCE_BUNDLE.getString("phone_number_exists"));
                }
            }
            if( phoneResponse != null ){
                String phone = findPersonByPhone(personRequestDto.getPhone()).getPhone();

                if( StringUtils.hasText(personRequestDto.getPhone()) ){
                    if( personRequestDto.getPhone().equals(phone) ){
                        throw new CheckUniqueFieldsException(Person.class, RESOURCE_BUNDLE.getString("phone_exists"));
                    }
                }
            }
        }
    }

    private void checkValuesFromReader(String referenceName, Byte value){
        try{
            if( StringUtils.hasText(referenceName) && value != null ){
                List<ReferenceValueViewTable> values = referenceValueReader.getAllValuesByReferenceName(referenceName);
                boolean valid = values.stream().anyMatch(referenceValue -> value.equals(referenceValue.getValueIndex()));

                if( !valid ){
                    throw new ReferenceNameNotFoundException(ReferenceValueReader.class, RESOURCE_BUNDLE.getString("reference_value_wrong"));
                }
            }
        }
        catch(Exception exception){
            exception.printStackTrace();
        }
    }

    public void validateValuesFromReader(PersonRequestDto personRequestDto){
        if( personRequestDto != null ){
            checkValuesFromReader("gender", personRequestDto.getGender());
            checkValuesFromReader("marriage_status", personRequestDto.getMarriageStatus());
            checkValuesFromReader("military_service_status", personRequestDto.getMilitaryServiceStatus());
        }
    }

    public Specification<Person> personSpecification(PersonRequestDto personRequestDto){
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (personRequestDto == null) {
                return cb.conjunction();
            }
            if (StringUtils.hasText(personRequestDto.getFirstName())) {
                predicates.add(cb.like(cb.lower(root.get("firstName")), "%" + personRequestDto.getFirstName().toLowerCase() + "%"));
            }
            if (StringUtils.hasText(personRequestDto.getLastName())) {
                predicates.add(cb.like(cb.lower(root.get("lastName")), "%" + personRequestDto.getLastName().toLowerCase() + "%"));
            }
            if (StringUtils.hasText(personRequestDto.getNationalCode())) {
                predicates.add(cb.equal(root.get("nationalCode"), personRequestDto.getNationalCode()));
            }
            if (StringUtils.hasText(personRequestDto.getPhoneNumber())) {
                predicates.add(cb.equal(root.get("phoneNumber"), personRequestDto.getPhoneNumber()));
            }
            if (StringUtils.hasText(personRequestDto.getPhone())) {
                predicates.add(cb.equal(root.get("phone"), personRequestDto.getPhone()));
            }
            if (personRequestDto.getGender() != null) {
                predicates.add(cb.equal(root.get("gender"), personRequestDto.getGender()));
            }
            if (personRequestDto.getMarriageStatus() != null) {
                predicates.add(cb.equal(root.get("marriageStatus"), personRequestDto.getMarriageStatus()));
            }
            if (personRequestDto.getMilitaryServiceStatus() != null) {
                predicates.add(cb.equal(root.get("militaryServiceStatus"), personRequestDto.getMilitaryServiceStatus()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    public List<PersonResponseDto> personSearchSpecification(PersonRequestDto personRequestDto) {
        if( personRequestDto != null ){
            Specification<Person> spec = personSpecification(personRequestDto);
            List<Person> people = personRepository.findAll(spec);
            return personConverter.convertToDtoList(people);
        }
        else{
            throw new InputNullException(Person.class, RESOURCE_BUNDLE.getString("person_input_null"));
        }
    }

    @Override
    public List<PersonResponseDto> findAllPeopleLimitByTen() {
        List<Person> findTopTen = personRepository.findAll().stream()
                .limit(10)
                .toList();

        return personConverter.convertToDtoList(findTopTen);
    }
}