package com.example.library.model.dtos.request;

import com.example.library.model.entities.AccessLevel;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@ToString
public class RoleRequestDto {
    private Long id;
    private String roleFaName;
    private String roleEnName;
    private List<AccessLevel> accessLevels = new ArrayList<>();
    private LocalDate createdDate;
    private LocalTime createdTime;
    private String createdBy;
    private LocalDate modifiedDate;
    private LocalTime modifiedTime;
    private String modifiedBy;
    private Integer version;

    public Long getId() {
        return id;
    }

    public RoleRequestDto setId(Long id) {
        this.id = id;
        return this;
    }

    public List<AccessLevel> getAccessLevels() {
        return accessLevels;
    }

    public RoleRequestDto setAccessLevels(List<AccessLevel> accessLevels) {
        this.accessLevels = accessLevels;
        return this;
    }

    public String getRoleFaName() {
        return roleFaName;
    }

    public RoleRequestDto setRoleFaName(String roleFaName) {
        this.roleFaName = roleFaName;
        return this;
    }

    public String getRoleEnName() {
        return roleEnName;
    }

    public RoleRequestDto setRoleEnName(String roleEnName) {
        this.roleEnName = roleEnName;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public RoleRequestDto setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public RoleRequestDto setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public RoleRequestDto setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    public RoleRequestDto setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
        return this;
    }

    public LocalTime getModifiedTime() {
        return modifiedTime;
    }

    public RoleRequestDto setModifiedTime(LocalTime modifiedTime) {
        this.modifiedTime = modifiedTime;
        return this;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public RoleRequestDto setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
        return this;
    }

    public Integer getVersion() {
        return version;
    }

    public RoleRequestDto setVersion(Integer version) {
        this.version = version;
        return this;
    }
}