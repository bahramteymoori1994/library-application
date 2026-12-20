package com.example.library.repositories;

import com.example.library.model.readers.ReferenceValueViewTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReferenceValueRepository extends JpaRepository<ReferenceValueViewTable, Long> {

    @Query(value = "SELECT * FROM reference_value_view_table ReferenceValue WHERE ReferenceValue.reference_en_name = 'gender'",nativeQuery = true)
    List<ReferenceValueViewTable> findReferenceValueViewTableByGender();

    @Query(value = "SELECT * FROM reference_value_view_table ReferenceValue WHERE ReferenceValue.reference_en_name = 'marriageStatus'",nativeQuery = true)
    List<ReferenceValueViewTable> findReferenceValueViewTableByMarriageStatus();

    @Query(value = "SELECT * FROM reference_value_view_table ReferenceValue WHERE ReferenceValue.reference_en_name = 'militaryServiceStatus'",nativeQuery = true)
    List<ReferenceValueViewTable> findReferenceValueViewTableByMilitaryServiceStatus();
    @Query(value = "SELECT * FROM reference_value_view_table ReferenceValue WHERE ReferenceValue.reference_en_name = 'yesNoStatus'",nativeQuery = true)
    List<ReferenceValueViewTable> findReferenceValueViewTableByYesNoStatus();
}