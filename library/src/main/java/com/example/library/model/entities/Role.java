package com.example.library.model.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "role_tbl")
@ToString
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "ROLE_FA_NAME", columnDefinition = "nvarchar(50)", nullable = false, unique = true)
    @NotNull(message = "نقش فارسی الزامی است")
    private String roleFaName;

    @Column(name = "ROLE_EN_NAME", columnDefinition = "varchar(50)", nullable = false, unique = true)
    @NotNull(message = "نقش انگلیسی الزامی است")
    private String roleEnName;

    @Column(name = "CREATED_DATE", columnDefinition = "date", nullable = false)
    private LocalDate createdDate;

    @Column(name = "CREATED_TIME", columnDefinition = "time", nullable = false)
    private LocalTime createdTime;

    @Column(name = "CREATED_BY", columnDefinition = "varchar(30)", nullable = false)
    private String createdBy;

    @Column(name = "MODIFIED_DATE", columnDefinition = "date")
    private LocalDate modifiedDate;

    @Column(name = "MODIFIED_TIME", columnDefinition = "time")
    private LocalTime modifiedTime;

    @Column(name = "MODIFIED_BY", columnDefinition = "varchar(30)")
    private String modifiedBy;

    @ManyToMany(cascade = CascadeType.MERGE)
    @JoinTable(name = "ACCESS_LEVEL_ROLE_TBL", joinColumns = @JoinColumn(name = "ROLE_ID", referencedColumnName = "id",
    foreignKey = @ForeignKey(name ="FK_ROLE_ACCESS_ID")), inverseJoinColumns = @JoinColumn(name = "ACCESS_LEVEL_ID",
    referencedColumnName = "id", foreignKey = @ForeignKey(name = "FK_ACCESS_LEVEL_ID")))
    private List<AccessLevel> accessLevels = new ArrayList<>();

    @Column(name = "VERSION")
    @Version
    private Integer version;

    public Role() {
    }

    public Role(Long id, String roleFaName, String roleEnName, LocalDate createdDate, LocalTime createdTime, String createdBy, LocalDate modifiedDate, LocalTime modifiedTime, String modifiedBy, List<AccessLevel> accessLevels, Integer version) {
        this.id = id;
        this.roleFaName = roleFaName;
        this.roleEnName = roleEnName;
        this.createdDate = createdDate;
        this.createdTime = createdTime;
        this.createdBy = createdBy;
        this.modifiedDate = modifiedDate;
        this.modifiedTime = modifiedTime;
        this.modifiedBy = modifiedBy;
        this.accessLevels = accessLevels;
        this.version = version;
    }

    public List<AccessLevel> getAccessLevels() {
        return accessLevels;
    }

    public Role setAccessLevels(List<AccessLevel> accessLevels) {
        this.accessLevels = accessLevels;
        return this;
    }

    public Long getId() {
        return id;
    }

    public Role setId(Long id) {
        this.id = id;
        return this;
    }

    public String getRoleFaName() {
        return roleFaName;
    }

    public Role setRoleFaName(String roleFaName) {
        this.roleFaName = roleFaName;
        return this;
    }

    public String getRoleEnName() {
        return roleEnName;
    }

    public Role setRoleEnName(String roleEnName) {
        this.roleEnName = roleEnName;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public Role setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public Role setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public Role setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    public Role setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
        return this;
    }

    public LocalTime getModifiedTime() {
        return modifiedTime;
    }

    public Role setModifiedTime(LocalTime modifiedTime) {
        this.modifiedTime = modifiedTime;
        return this;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public Role setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
        return this;
    }

    public Integer getVersion() {
        return version;
    }

    public Role setVersion(Integer version) {
        this.version = version;
        return this;
    }
}