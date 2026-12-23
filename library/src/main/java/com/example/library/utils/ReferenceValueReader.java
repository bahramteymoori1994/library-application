package com.example.library.utils;

import com.example.library.exceptions.ReferenceNameNotFoundException;
import com.example.library.model.readers.ReferenceValueViewTable;
import com.example.library.repositories.view.ReferenceValueRepository;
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

    public void checkValuesFromReader(String referenceName, Byte value){
        try{
            if( StringUtils.hasText(referenceName) && value != null){
                List<ReferenceValueViewTable> values = referenceValueRepository.findAllValuesByEnglishReferenceName(referenceName);
                boolean valid = values.stream().anyMatch(referenceValue -> value.equals(referenceValue.getValueIndex()));

                if(!valid){
                    throw new ReferenceNameNotFoundException(ReferenceValueReader.class, RESOURCE_BUNDLE.getString("reference_value_wrong"));
                }
            }
        }
        catch(Exception exception){
            exception.printStackTrace();
        }
    }
}