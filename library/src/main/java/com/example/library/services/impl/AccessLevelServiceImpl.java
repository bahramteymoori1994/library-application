package com.example.library.services.impl;

import com.example.library.converters.AccessLevelConverter;
import com.example.library.exceptions.CheckUniqueFieldsException;
import com.example.library.model.dtos.request.AccessLevelRequestDto;
import com.example.library.model.dtos.response.AccessLevelResponseDto;
import com.example.library.model.entities.AccessLevel;
import com.example.library.repositories.AccessLevelRepository;
import com.example.library.services.interfaces.AccessLevelService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.ResourceBundle;

@Service
public class AccessLevelServiceImpl implements AccessLevelService {
    private final AccessLevelRepository accessLevelRepository;
    private final AccessLevelConverter accessLevelConverter;
    private final ResourceBundle RESOURCE_BUNDLE = ResourceBundle.getBundle("resourceBundle");

    public AccessLevelServiceImpl(AccessLevelRepository accessLevelRepository, AccessLevelConverter accessLevelConverter) {
        this.accessLevelRepository = accessLevelRepository;
        this.accessLevelConverter = accessLevelConverter;
    }

    @Override
    public AccessLevelResponseDto save(AccessLevelRequestDto accessLevelRequestDto) throws Exception {
        try{
            AccessLevelResponseDto accessLevelResponseDto = new AccessLevelResponseDto();

            if( accessLevelRequestDto != null ){
                fillAccessLevelCreatedFields(accessLevelRequestDto);
                checkAccessLevelUniqueFieldsBeforeSave(accessLevelRequestDto);

                AccessLevel accessLevel = accessLevelConverter.convertToEntity(accessLevelRequestDto);
                AccessLevel savedAccessLevel =  accessLevelRepository.save(accessLevel);

                accessLevelResponseDto = accessLevelConverter.convertToDto(savedAccessLevel);
            }
            return accessLevelResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public AccessLevelResponseDto update(AccessLevelRequestDto accessLevelRequestDto) throws Exception {
        try{
            AccessLevelResponseDto accessLevelResponseDto = new AccessLevelResponseDto();

            if( accessLevelRequestDto != null ){
                fillAccessLevelCreatedFields(accessLevelRequestDto);
                checkAccessLevelUniqueFieldsBeforeSave(accessLevelRequestDto);

                AccessLevel accessLevel = accessLevelConverter.convertToEntity(accessLevelRequestDto);
                AccessLevel updatedAccessLevel =  accessLevelRepository.save(accessLevel);

                accessLevelResponseDto = accessLevelConverter.convertToDto(updatedAccessLevel);
            }
            return accessLevelResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public AccessLevelResponseDto findById(Long id) {
        try{
            AccessLevelResponseDto accessLevelResponseDto = new AccessLevelResponseDto();

            if( id != null ){
                AccessLevel findAccessLevelById = accessLevelRepository.findById(id).orElse(null);

                if( findAccessLevelById != null ){
                    accessLevelResponseDto = accessLevelConverter.convertToDto(findAccessLevelById);
                }
            }
            return accessLevelResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    @Override
    public List<AccessLevelResponseDto> findAll() {
        List<AccessLevel>  accessLevels = accessLevelRepository.findAll().stream()
                                                                         .limit(10)
                                                                         .toList();
        return  accessLevelConverter.convertToDtoList(accessLevels);
    }

    @Override
    public AccessLevelResponseDto findAccessLevelByAccessLevelTitle(String accessLevelTitle) {
        try{
            AccessLevelResponseDto accessLevelResponseDto = new AccessLevelResponseDto();

            if(StringUtils.hasText(accessLevelTitle)){
                AccessLevel findAccessLevelByAccessTitle = accessLevelRepository.findAccessLevelByAccessLevelTitle(accessLevelTitle);
                accessLevelResponseDto = accessLevelConverter.convertToDto(findAccessLevelByAccessTitle);
            }
            return accessLevelResponseDto;
        }
        catch(Exception exception){
            exception.printStackTrace();
            throw exception;
        }
    }

    private void checkAccessLevelUniqueFieldsBeforeSave(AccessLevelRequestDto accessLevelRequestDto){
        if( accessLevelRequestDto != null ){
            AccessLevelResponseDto accessLevelResponseDto = findAccessLevelByAccessLevelTitle(accessLevelRequestDto.getAccessLevelTitle());

            if( accessLevelResponseDto != null ){
                if( accessLevelRequestDto.getAccessLevelTitle().equals(accessLevelResponseDto.getAccessLevelTitle()) ){
                    throw new CheckUniqueFieldsException(AccessLevel.class, RESOURCE_BUNDLE.getString("access_level_title_exists"));
                }
            }
        }
    }
}