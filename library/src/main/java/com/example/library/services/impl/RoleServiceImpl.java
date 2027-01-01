package com.example.library.services.impl;

import com.example.library.converters.RoleConverter;
import com.example.library.exceptions.CheckUniqueFieldsException;
import com.example.library.exceptions.IdNotFoundException;
import com.example.library.exceptions.InputNullException;
import com.example.library.model.dtos.request.RoleRequestDto;
import com.example.library.model.dtos.response.RoleResponseDto;
import com.example.library.model.entities.AccessLevel;
import com.example.library.model.entities.Person;
import com.example.library.model.entities.Role;
import com.example.library.repositories.AccessLevelRepository;
import com.example.library.repositories.RoleRepository;
import com.example.library.services.interfaces.RoleService;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleConverter roleConverter;
    private final AccessLevelRepository accessLevelRepository;
    private final ResourceBundle RESOURCE_BUNDLE = ResourceBundle.getBundle("resourceBundle");

    public RoleServiceImpl(RoleRepository roleRepository, RoleConverter roleConverter, AccessLevelRepository accessLevelRepository) {
        this.roleRepository = roleRepository;
        this.roleConverter = roleConverter;
        this.accessLevelRepository = accessLevelRepository;
    }

    @Override
    public RoleResponseDto save(RoleRequestDto roleRequestDto) throws Exception {
        try{
            RoleResponseDto roleResponseDto = new RoleResponseDto();

            if( roleRequestDto != null ){
                fillRoleCreatedFields(roleRequestDto);
                checkRoleUniqueFields(roleRequestDto);
                checkAccessLevels(roleRequestDto);

                Role role = roleConverter.convertToEntity(roleRequestDto);
                Role savedRole = roleRepository.save(role);

                roleResponseDto = roleConverter.convertToDto(savedRole);
            }
            return roleResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public RoleResponseDto update(RoleRequestDto roleRequestDto) throws Exception {
        try{
            RoleResponseDto roleResponseDto = new RoleResponseDto();

            if( roleRequestDto != null ){
                fillRoleCreatedFields(roleRequestDto);
                checkAccessLevels(roleRequestDto);

                Role role = roleConverter.convertToEntity(roleRequestDto);
                Role updatedRole = roleRepository.save(role);

                roleResponseDto = roleConverter.convertToDto(updatedRole);
            }
            return roleResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public RoleResponseDto findById(Long id) {
        try{
            RoleResponseDto roleResponseDto = new RoleResponseDto();

            if( id != null ){
                Role findRoleById =  roleRepository.findById(id).orElse(null);

                if( findRoleById != null ){
                    roleResponseDto = roleConverter.convertToDto(findRoleById);
                }
                else{
                    throw new IdNotFoundException(Role.class, RESOURCE_BUNDLE.getString("role_id_not_found"));
                }
            }
            return roleResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public List<RoleResponseDto> findAll() {
        List<Role> findAllRoles =  roleRepository.findAll();
        return roleConverter.convertToDtoList(findAllRoles);
    }

    @Override
    public RoleResponseDto findRoleByRoleEnName(String roleEnName) {
        try{
            RoleResponseDto roleResponseDto = new RoleResponseDto();

            if(StringUtils.hasText(roleEnName)){
                Role findRoleByEnName = roleRepository.findRoleByRoleEnName(roleEnName);
                roleResponseDto = roleConverter.convertToDto(findRoleByEnName);
            }
            return roleResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public RoleResponseDto findRoleByRoleFaName(String roleFaName) {
        try{
            RoleResponseDto roleResponseDto = new RoleResponseDto();

            if( StringUtils.hasText(roleFaName) ){
                Role findRoleByFaName = roleRepository.findRoleByRoleFaName(roleFaName);
                roleResponseDto = roleConverter.convertToDto(findRoleByFaName);
            }
            return roleResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    public Specification<Role> roleSpecification(RoleRequestDto roleRequestDto){
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (roleRequestDto == null) {
                return cb.conjunction();
            }
            if (StringUtils.hasText(roleRequestDto.getRoleEnName())) {
                predicates.add(cb.equal(root.get("roleEnName"), roleRequestDto.getRoleEnName()));
            }
            if (StringUtils.hasText(roleRequestDto.getRoleFaName())) {
                predicates.add(cb.equal(root.get("roleFaName"), roleRequestDto.getRoleFaName()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    public List<RoleResponseDto> findAllRolesSpecification(RoleRequestDto roleRequestDto) {
        if( roleRequestDto != null ){
            Specification<Role> spec = roleSpecification(roleRequestDto);
            List<Role> roles = roleRepository.findAll(spec);
            return roleConverter.convertToDtoList(roles);
        }
        else{
            throw new InputNullException(Person.class, RESOURCE_BUNDLE.getString("person_input_null"));
        }
    }

    private void checkRoleUniqueFields(RoleRequestDto roleRequestDto) {
        try{
            if( roleRequestDto != null ){
                RoleResponseDto roleEnNameResponse = findRoleByRoleEnName(roleRequestDto.getRoleEnName());
                RoleResponseDto roleFaNameResponse = findRoleByRoleFaName(roleRequestDto.getRoleFaName());

                if( roleEnNameResponse != null ){
                    String roleEnName = roleRequestDto.getRoleEnName();

                    if( roleEnName.equals(roleEnNameResponse.getRoleEnName()) ){
                        throw new CheckUniqueFieldsException(Role.class, RESOURCE_BUNDLE.getString("role_en_name_exists"));
                    }
                }
                if( roleFaNameResponse != null ){
                    String roleFaName = roleRequestDto.getRoleFaName();

                    if( roleFaName.equals(roleFaNameResponse.getRoleFaName()) ){
                        throw new CheckUniqueFieldsException(Role.class, RESOURCE_BUNDLE.getString("role_fa_name_exists"));
                    }
                }
            }
        }
        catch(Exception exception){
            exception.printStackTrace();
        }
    }

    private void checkAccessLevels(RoleRequestDto roleRequestDto) {
        try {
            if (roleRequestDto != null && roleRequestDto.getAccessLevels() != null) {
                List<AccessLevel> accessLevels = new ArrayList<>();

                for (AccessLevel accessLevel : roleRequestDto.getAccessLevels()) {
                    if( accessLevel.getId() != null ){
                        AccessLevel findAccessLevelById = accessLevelRepository.findById(accessLevel.getId()).orElse(null);

                        if( findAccessLevelById != null ){
                            accessLevels.add(findAccessLevelById);
                        }
                        else{
                            throw new IdNotFoundException(Role.class, RESOURCE_BUNDLE.getString("access_level_id_not_found"));
                        }
                    }
                }
                roleRequestDto.setAccessLevels(accessLevels);
            }
        } catch (Exception exception) {
            exception.printStackTrace();
            throw exception;
        }
    }
}