package com.example.library.utils;

import com.example.library.model.readers.ReferenceValueViewTable;
import com.example.library.repositories.ReferenceValueRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ReferenceValueReader {
    private final ReferenceValueRepository referenceValueRepository;

    public ReferenceValueReader(ReferenceValueRepository referenceValueRepository) {
        this.referenceValueRepository = referenceValueRepository;
    }

    public List<ReferenceValueViewTable> getGenderFromReader() throws Exception {
        List<ReferenceValueViewTable> referenceValueViewTables = referenceValueRepository.findReferenceValueViewTableByGender();

        if( !referenceValueViewTables.isEmpty() ){
            return referenceValueViewTables;
        }
        else{
            throw new Exception("List of genders is empty");
        }
    }

    public List<ReferenceValueViewTable> getMarriageStatusFromReader() throws Exception {
        List<ReferenceValueViewTable>  referenceValueViewTables = referenceValueRepository.findReferenceValueViewTableByMarriageStatus();

        if( !referenceValueViewTables.isEmpty() ){
            return  referenceValueViewTables;
        }
        else{
            throw new Exception("List of marriage status is empty");
        }
    }

    public List<ReferenceValueViewTable> getMilitaryServiceStatusFromReader() throws Exception {
        List<ReferenceValueViewTable> referenceValueViewTables = referenceValueRepository.findReferenceValueViewTableByMilitaryServiceStatus();

        if( !referenceValueViewTables.isEmpty() ){
            return  referenceValueViewTables;
        }
        else{
            throw new Exception("List of military service status is empty");
        }
    }

    public List<ReferenceValueViewTable> getYesNoStatusFromReader() throws Exception {
        List<ReferenceValueViewTable> referenceValueViewTables = referenceValueRepository.findReferenceValueViewTableByYesNoStatus();

        if( !referenceValueViewTables.isEmpty() ){
            return  referenceValueViewTables;
        }
        else{
            throw new Exception("List of yesNoStatus is empty");
        }
    }
}