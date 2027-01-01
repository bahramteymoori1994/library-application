package com.example.library.model.dtos.view;

import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;

@ToString
public class RoleViewDto {
    private Long roleId;
    private String roleFaName;
    private String roleEnName;
    private Long accessLevelId;
    private String accessLevelTitle;
    private LocalDate createdDate;
    private LocalTime createdTime;
    private String createdBy;

    public RoleViewDto() {
    }

    public Long getRoleId() {
        return roleId;
    }

    public RoleViewDto setRoleId(Long roleId) {
        this.roleId = roleId;
        return this;
    }

    public String getRoleFaName() {
        return roleFaName;
    }

    public RoleViewDto setRoleFaName(String roleFaName) {
        this.roleFaName = roleFaName;
        return this;
    }

    public String getRoleEnName() {
        return roleEnName;
    }

    public RoleViewDto setRoleEnName(String roleEnName) {
        this.roleEnName = roleEnName;
        return this;
    }

    public Long getAccessLevelId() {
        return accessLevelId;
    }

    public RoleViewDto setAccessLevelId(Long accessLevelId) {
        this.accessLevelId = accessLevelId;
        return this;
    }

    public String getAccessLevelTitle() {
        return accessLevelTitle;
    }

    public RoleViewDto setAccessLevelTitle(String accessLevelTitle) {
        this.accessLevelTitle = accessLevelTitle;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public RoleViewDto setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public RoleViewDto setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public RoleViewDto setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }
}