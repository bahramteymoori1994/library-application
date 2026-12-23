package com.example.library.services.impl;

import com.example.library.converters.UserConverter;
import com.example.library.exceptions.CheckUniqueFieldsException;
import com.example.library.exceptions.IdNotFoundException;
import com.example.library.exceptions.InputNullException;
import com.example.library.model.dtos.request.UserRequestDto;
import com.example.library.model.dtos.response.UserResponseDto;
import com.example.library.model.entities.Person;
import com.example.library.model.entities.Role;
import com.example.library.model.entities.User;
import com.example.library.repositories.PersonRepository;
import com.example.library.repositories.RoleRepository;
import com.example.library.repositories.UserRepository;
import com.example.library.services.interfaces.UserService;
import com.example.library.utils.ReferenceValueReader;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserConverter userConverter;
    private final ReferenceValueReader referenceValueReader;
    private final PersonRepository personRepository;
    private final RoleRepository roleRepository;
    private final ResourceBundle RESOURCE_BUNDLE =  ResourceBundle.getBundle("resourceBundle");

    public UserServiceImpl(UserRepository userRepository, UserConverter userConverter, ReferenceValueReader referenceValueReader, PersonRepository personRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.userConverter = userConverter;
        this.referenceValueReader = referenceValueReader;
        this.personRepository = personRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public UserResponseDto findUserByUsername(String username) {
        try{
            UserResponseDto userResponseDto = new UserResponseDto();

            if(StringUtils.hasText(username)){
                User findUserByUsername = userRepository.findUserByUsername(username);
                userResponseDto = userConverter.convertToDto(findUserByUsername);
            }
            return userResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public UserResponseDto findUserByEmail(String email) {
        try{
            UserResponseDto userResponseDto = new UserResponseDto();

            if( StringUtils.hasText(email) ){
                User findUserByEmail = userRepository.findUserByEmail(email);
                userResponseDto = userConverter.convertToDto(findUserByEmail);
            }
            return userResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public List<UserResponseDto> findAllUsersLimitByTen() {
        List<User> findAllUsersLimitByTen = userRepository.findAll().stream()
                .limit(10)
                .toList();

        return userConverter.convertToDtoList(findAllUsersLimitByTen);
    }

    @Override
    public UserResponseDto save(UserRequestDto userRequestDto) throws Exception {
        try{
            UserResponseDto userResponseDto = new UserResponseDto();

            if( userRequestDto != null ){
                fillUserCreatedFields(userRequestDto);
                checkUserUniqueFields(userRequestDto);
                validateValuesFromReader(userRequestDto);
                checkPerson(userRequestDto);
                checkRoles(userRequestDto);

                User user = userConverter.convertToEntity(userRequestDto);
                User savedUser = userRepository.save(user);

                userResponseDto = userConverter.convertToDto(savedUser);
            }
            return userResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public UserResponseDto update(UserRequestDto userRequestDto) throws Exception {
        try{
            UserResponseDto userResponseDto = new UserResponseDto();

            if( userRequestDto != null ){
                fillUserCreatedFields(userRequestDto);
                validateValuesFromReader(userRequestDto);

                User user = userConverter.convertToEntity(userRequestDto);
                User updatedUser = userRepository.save(user);

                userResponseDto = userConverter.convertToDto(updatedUser);
            }
            return userResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public UserResponseDto findById(Long id) {
        try{
            UserResponseDto userResponseDto = new UserResponseDto();

            if( id != null ){
                User findUserById = userRepository.findById(id).orElse(null);

                if( findUserById != null ){
                    userResponseDto = userConverter.convertToDto(findUserById);
                }
                else{
                    throw new IdNotFoundException(User.class, RESOURCE_BUNDLE.getString("user_id_not_found"));
                }
            }
            return userResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public List<UserResponseDto> findAll() {
        List<User> findAllUsers = userRepository.findAll();
        return userConverter.convertToDtoList(findAllUsers);
    }

    private void checkUserUniqueFields(UserRequestDto userRequestDto) {
        UserResponseDto usernameResponse = findUserByUsername(userRequestDto.getUsername());
        UserResponseDto emailResponse = findUserByEmail(userRequestDto.getEmail());

        if( usernameResponse != null ){
            String username = userRequestDto.getUsername();

            if( username.equals(usernameResponse.getUsername()) ){
                throw new CheckUniqueFieldsException(User.class, RESOURCE_BUNDLE.getString("username_exists"));
            }
        }
        if( emailResponse != null ){
            String email = userRequestDto.getEmail();

            if( email.equals(emailResponse.getEmail()) ){
                throw new CheckUniqueFieldsException(User.class, RESOURCE_BUNDLE.getString("email_exists"));
            }
        }
    }

    private void validateValuesFromReader(UserRequestDto userRequestDto){
        if( userRequestDto != null ){
            referenceValueReader.checkValuesFromReader("active_status", userRequestDto.getActiveStatus());
        }
    }

    private void checkPerson(UserRequestDto userRequestDto) {
        try{
            if( userRequestDto != null ){
                Person findPersonById = personRepository.findById(userRequestDto.getPerson().getId()).orElse(null);

                if( findPersonById != null ){
                    userRequestDto.setPerson(findPersonById);
                }
                else{
                    throw new IdNotFoundException(User.class, RESOURCE_BUNDLE.getString("person_id_not_found"));
                }
            }
        }
        catch(Exception exception){
            exception.printStackTrace();
        }
    }

    private void checkRoles(UserRequestDto userRequestDto) {
        try {
            if (userRequestDto != null && userRequestDto.getRoles() != null) {
                List<Role> roles = new ArrayList<>();

                for (Role role : userRequestDto.getRoles()) {
                    if (role.getId() != null) {
                        Role findRoleById = roleRepository.findById(role.getId()).orElse(null);

                        if (findRoleById != null) {
                            roles.add(findRoleById);
                        }
                        else {
                            throw new IdNotFoundException(Role.class, RESOURCE_BUNDLE.getString("role_id_not_found"));
                        }
                    }
                }
                userRequestDto.setRoles(roles);
            }
        } catch (Exception exception) {
            exception.printStackTrace();
            throw exception;
        }
    }

    public Specification<User> userSpecification(UserRequestDto userRequestDto){
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (userRequestDto == null) {
                return cb.conjunction();
            }
            if (StringUtils.hasText(userRequestDto.getUsername())) {
                predicates.add(cb.like(cb.lower(root.get("username")), userRequestDto.getUsername()));
            }
            if (StringUtils.hasText(userRequestDto.getEmail())) {
                predicates.add(cb.like(cb.lower(root.get("email")), userRequestDto.getEmail()));
            }
            if (userRequestDto.getActiveStatus() != null) {
                predicates.add(cb.equal(root.get("gender"), userRequestDto.getActiveStatus()));
            }
            if (userRequestDto.getCreatedDate() != null) {
                predicates.add(cb.equal(root.get("createdDate"), userRequestDto.getCreatedDate()));
            }
            if (StringUtils.hasText(userRequestDto.getCreatedBy())) {
                predicates.add(cb.like(cb.lower(root.get("createdBy")), userRequestDto.getCreatedBy()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    public List<UserResponseDto> userSearchSpecification(UserRequestDto userRequestDto) {
        if( userRequestDto != null ){
            Specification<User> spec = userSpecification(userRequestDto);
            List<User> users = userRepository.findAll(spec);
            return userConverter.convertToDtoList(users);
        }
        else{
            throw new InputNullException(Person.class, RESOURCE_BUNDLE.getString("person_input_null"));
        }
    }
}