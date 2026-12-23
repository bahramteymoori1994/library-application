package com.example.library.repositories.view;

import com.example.library.model.readers.ReferenceValueViewTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReferenceValueRepository extends JpaRepository<ReferenceValueViewTable, Long> {

    @Query(value = "SELECT * FROM reference_value_view_table ReferenceValueTable WHERE ReferenceValueTable.reference_en_name = :englishReferenceName" , nativeQuery = true)
    List<ReferenceValueViewTable> findAllValuesByEnglishReferenceName(@Param("englishReferenceName") String englishReferenceName);
}