package com.example.library.model.dtos.view;

import java.time.LocalDate;
import java.time.LocalTime;

public class UserViewDto {
    private Long userId;
    private String username;
    private String email;
    private Long personId;
    private String firstName;
    private String lastName;
    private String nationalCode;
    private Long roleId;
    private Long accessLevelId;
    private String accessLevelTitle;
    private String roleFaName;
    private String roleEnName;
    private Byte activeStatus;
    private LocalDate createdDate;
    private LocalTime createdTime;
    private String createdBy;

    public Long getUserId() {
        return userId;
    }

    public UserViewDto setUserId(Long userId) {
        this.userId = userId;
        return this;
    }

    public Long getAccessLevelId() {
        return accessLevelId;
    }

    public UserViewDto setAccessLevelId(Long accessLevelId) {
        this.accessLevelId = accessLevelId;
        return this;
    }

    public String getAccessLevelTitle() {
        return accessLevelTitle;
    }

    public UserViewDto setAccessLevelTitle(String accessLevelTitle) {
        this.accessLevelTitle = accessLevelTitle;
        return this;
    }

    public String getUsername() {
        return username;
    }

    public UserViewDto setUsername(String username) {
        this.username = username;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public UserViewDto setEmail(String email) {
        this.email = email;
        return this;
    }

    public Long getPersonId() {
        return personId;
    }

    public UserViewDto setPersonId(Long personId) {
        this.personId = personId;
        return this;
    }

    public String getFirstName() {
        return firstName;
    }

    public UserViewDto setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public String getLastName() {
        return lastName;
    }

    public UserViewDto setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public String getNationalCode() {
        return nationalCode;
    }

    public UserViewDto setNationalCode(String nationalCode) {
        this.nationalCode = nationalCode;
        return this;
    }

    public Long getRoleId() {
        return roleId;
    }

    public UserViewDto setRoleId(Long roleId) {
        this.roleId = roleId;
        return this;
    }

    public String getRoleFaName() {
        return roleFaName;
    }

    public UserViewDto setRoleFaName(String roleFaName) {
        this.roleFaName = roleFaName;
        return this;
    }

    public String getRoleEnName() {
        return roleEnName;
    }

    public UserViewDto setRoleEnName(String roleEnName) {
        this.roleEnName = roleEnName;
        return this;
    }

    public Byte getActiveStatus() {
        return activeStatus;
    }

    public UserViewDto setActiveStatus(Byte activeStatus) {
        this.activeStatus = activeStatus;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public UserViewDto setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public UserViewDto setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public UserViewDto setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }
}