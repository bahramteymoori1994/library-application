package com.example.library.model.dtos.response;

import com.example.library.model.entities.AccessLevel;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class RoleResponseDto {
    private Long id;
    private String roleFaName;
    private String roleEnName;
    private LocalDate createdDate;
    private LocalTime createdTime;
    private String createdBy;
    private List<AccessLevel> accessLevels = new ArrayList<>();
    private LocalDate modifiedDate;
    private LocalTime modifiedTime;
    private String modifiedBy;
    private Integer version;

    public Long getId() {
        return id;
    }

    public List<AccessLevel> getAccessLevels() {
        return accessLevels;
    }

    public RoleResponseDto setAccessLevels(List<AccessLevel> accessLevels) {
        this.accessLevels = accessLevels;
        return this;
    }

    public RoleResponseDto setId(Long id) {
        this.id = id;
        return this;
    }

    public String getRoleFaName() {
        return roleFaName;
    }

    public RoleResponseDto setRoleFaName(String roleFaName) {
        this.roleFaName = roleFaName;
        return this;
    }

    public String getRoleEnName() {
        return roleEnName;
    }

    public RoleResponseDto setRoleEnName(String roleEnName) {
        this.roleEnName = roleEnName;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public RoleResponseDto setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public RoleResponseDto setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public RoleResponseDto setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    public RoleResponseDto setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
        return this;
    }

    public LocalTime getModifiedTime() {
        return modifiedTime;
    }

    public RoleResponseDto setModifiedTime(LocalTime modifiedTime) {
        this.modifiedTime = modifiedTime;
        return this;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public RoleResponseDto setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
        return this;
    }

    public Integer getVersion() {
        return version;
    }

    public RoleResponseDto setVersion(Integer version) {
        this.version = version;
        return this;
    }
}