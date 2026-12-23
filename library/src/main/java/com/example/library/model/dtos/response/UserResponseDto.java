package com.example.library.model.dtos.response;

import com.example.library.model.entities.Person;
import com.example.library.model.entities.Role;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@ToString
public class UserResponseDto {
    private Long id;
    private String username;
    private String password;
    private String email;
    private Person person;
    private LocalDate createdDate;
    private LocalTime createdTime;
    private String createdBy;
    private LocalDate modifiedDate;
    private LocalTime modifiedTime;
    private String modifiedBy;
    private Integer version;
    private Byte activeStatus;
    private List<Role> roles = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public UserResponseDto setId(Long id) {
        this.id = id;
        return this;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public UserResponseDto setRoles(List<Role> roles) {
        this.roles = roles;
        return this;
    }

    public Byte getActiveStatus() {
        return activeStatus;
    }

    public UserResponseDto setActiveStatus(Byte activeStatus) {
        this.activeStatus = activeStatus;
        return this;
    }

    public String getUsername() {
        return username;
    }

    public UserResponseDto setUsername(String username) {
        this.username = username;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public UserResponseDto setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public UserResponseDto setEmail(String email) {
        this.email = email;
        return this;
    }

    public Person getPerson() {
        return person;
    }

    public UserResponseDto setPerson(Person person) {
        this.person = person;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public UserResponseDto setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public UserResponseDto setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public UserResponseDto setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    public UserResponseDto setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
        return this;
    }

    public LocalTime getModifiedTime() {
        return modifiedTime;
    }

    public UserResponseDto setModifiedTime(LocalTime modifiedTime) {
        this.modifiedTime = modifiedTime;
        return this;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public UserResponseDto setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
        return this;
    }

    public Integer getVersion() {
        return version;
    }

    public UserResponseDto setVersion(Integer version) {
        this.version = version;
        return this;
    }
}