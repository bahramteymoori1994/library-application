package com.example.library.utils;

import com.example.library.exceptions.ReferenceNameNotFoundException;
import com.example.library.model.readers.ReferenceValueViewTable;
import com.example.library.repositories.ReferenceValueRepository;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.ResourceBundle;

@Component
public class ReferenceValueReader {
    private final ReferenceValueRepository referenceValueRepository;
    private final ResourceBundle RESOURCE_BUNDLE = ResourceBundle.getBundle("resourceBundle");

    public ReferenceValueReader(ReferenceValueRepository referenceValueRepository) {
        this.referenceValueRepository = referenceValueRepository;
    }

    public List<ReferenceValueViewTable> getAllValuesByReferenceName(String referenceName){
        if(StringUtils.hasText(referenceName)){
            List<ReferenceValueViewTable> referenceNames = referenceValueRepository.findAllValuesByEnglishReferenceName(referenceName);

            if( referenceNames.isEmpty() ){
                throw new ReferenceNameNotFoundException(ReferenceValueReader.class, RESOURCE_BUNDLE.getString("reference_value_from_reader_is_empty"));
            }

            return referenceNames;
        }
        else{
            throw new ReferenceNameNotFoundException(ReferenceValueReader.class, RESOURCE_BUNDLE.getString("reference_value_not_found"));
        }
    }
}