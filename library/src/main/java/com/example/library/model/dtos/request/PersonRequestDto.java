package com.example.library.model.dtos.request;

import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;

@ToString
public class PersonRequestDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String nationalCode;
    private String identityNumber;
    private String birthPlace;
    private String fatherName;
    private LocalDate birthDate;
    private Byte gender;
    private String phone;
    private String phoneNumber;
    private Byte marriageStatus;
    private Byte militaryServiceStatus;
    private LocalDate createdDate;
    private LocalTime createdTime;
    private String createdBy;
    private LocalDate modifiedDate;
    private LocalTime modifiedTime;
    private String modifiedBy;
    private Integer version;

    public PersonRequestDto() {
    }

    public Long getId() {
        return id;
    }

    public PersonRequestDto setId(Long id) {
        this.id = id;
        return this;
    }

    public String getFirstName() {
        return firstName;
    }

    public PersonRequestDto setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public String getLastName() {
        return lastName;
    }

    public PersonRequestDto setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public String getNationalCode() {
        return nationalCode;
    }

    public PersonRequestDto setNationalCode(String nationalCode) {
        this.nationalCode = nationalCode;
        return this;
    }

    public String getIdentityNumber() {
        return identityNumber;
    }

    public PersonRequestDto setIdentityNumber(String identityNumber) {
        this.identityNumber = identityNumber;
        return this;
    }

    public String getBirthPlace() {
        return birthPlace;
    }

    public PersonRequestDto setBirthPlace(String birthPlace) {
        this.birthPlace = birthPlace;
        return this;
    }

    public String getFatherName() {
        return fatherName;
    }

    public PersonRequestDto setFatherName(String fatherName) {
        this.fatherName = fatherName;
        return this;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public PersonRequestDto setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
        return this;
    }

    public Byte getGender() {
        return gender;
    }

    public PersonRequestDto setGender(Byte gender) {
        this.gender = gender;
        return this;
    }

    public String getPhone() {
        return phone;
    }

    public PersonRequestDto setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public PersonRequestDto setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    public Byte getMarriageStatus() {
        return marriageStatus;
    }

    public PersonRequestDto setMarriageStatus(Byte marriageStatus) {
        this.marriageStatus = marriageStatus;
        return this;
    }

    public Byte getMilitaryServiceStatus() {
        return militaryServiceStatus;
    }

    public PersonRequestDto setMilitaryServiceStatus(Byte militaryServiceStatus) {
        this.militaryServiceStatus = militaryServiceStatus;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public PersonRequestDto setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public PersonRequestDto setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public PersonRequestDto setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    public PersonRequestDto setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
        return this;
    }

    public LocalTime getModifiedTime() {
        return modifiedTime;
    }

    public PersonRequestDto setModifiedTime(LocalTime modifiedTime) {
        this.modifiedTime = modifiedTime;
        return this;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public PersonRequestDto setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
        return this;
    }

    public Integer getVersion() {
        return version;
    }

    public PersonRequestDto setVersion(Integer version) {
        this.version = version;
        return this;
    }
}