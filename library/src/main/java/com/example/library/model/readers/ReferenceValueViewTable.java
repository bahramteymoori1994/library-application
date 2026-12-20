package com.example.library.model.readers;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

@Getter
@Entity
@Immutable
@Table(name = "reference_value_view_table")
public class ReferenceValueViewTable {
    @Id
    @NotNull
    @Column(name = "reference_name_id", nullable = false)
    private Long referenceNameId;

    @Size(max = 50)
    @NotNull
    @Column(name = "reference_fa_name", nullable = false, length = 50)
    private String referenceFaName;

    @Size(max = 50)
    @NotNull
    @Column(name = "reference_en_name", nullable = false, length = 50)
    private String referenceEnName;

    @NotNull
    @Column(name = "value_index", nullable = false)
    private Byte valueIndex;

    @Size(max = 50)
    @NotNull
    @Column(name = "reference_value", nullable = false, length = 50)
    private String referenceValue;


}