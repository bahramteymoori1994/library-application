package com.example.library.model.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.ToString;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "person_tbl")
@ToString
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "FIRST_NAME", columnDefinition = "nvarchar(30)", nullable = false)
    @Size(min = 3, max = 30)
    @NotNull(message = "نام الزامی است")
    private String firstName;

    @Column(name = "LAST_NAME", columnDefinition = "nvarchar(50)", nullable = false)
    @Size(min = 3, max = 50)
    @NotNull(message = "نام خانوادگی الزامی است")
    private String lastName;

    @Column(name = "NATIONAL_CODE", columnDefinition = "char(10)", nullable = false, unique = true)
    @NotNull(message = "کد ملی الزامی است")
    @Pattern(regexp = "^[0-9]{10}$", message = "ساختار کد ملی معتبر نیست")
    private String nationalCode;

    @Column(name = "IDENTITY_NUMBER", columnDefinition = "varchar(10)", nullable = false)
    @Size(min = 2, max = 10)
    @NotNull(message = "شماره شناسنامه الزامی است")
    private String identityNumber;

    @Column(name = "BIRTH_PLACE", columnDefinition = "nvarchar(30)", nullable = false)
    @NotNull(message = "محل تولد الزامی است")
    private String birthPlace;

    @Column(name = "FATHER_NAME", columnDefinition = "nvarchar(30)", nullable = false)
    @Size(min = 2, max = 30)
    @NotNull(message = "نام پدر الزامی است")
    private String fatherName;

    @Column(name = "BIRTH_DATE", columnDefinition = "date", nullable = false)
    @NotNull(message = "تاریخ تولد الزامی است")
    private LocalDate birthDate;

    @Column(name = "GENDER", nullable = false)
    @NotNull(message = "جنسیت الزامی است")
    private Byte gender;

    @Column(name = "PHONE", columnDefinition = "char(10)", unique = true)
    private String phone;

    @Column(name = "PHONE_NUMBER", columnDefinition = "char(10)", nullable = false, unique = true)
    @NotNull(message = "تلفن همراه الزامی است")
    private String phoneNumber;

    @Column(name = "MARRIAGE_STATUS", nullable = false)
    @NotNull(message = "وضعیت تاهل الزامی است")
    private Byte marriageStatus;

    @Column(name = "MILITARY_SERVICE_STATUS")
    private Byte militaryServiceStatus;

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

    @Column(name = "VERSION")
    @Version
    private Integer version;

    public Person() {
    }

    public Person(Long id, String firstName, String lastName, String nationalCode, String identityNumber, String birthPlace, String fatherName, LocalDate birthDate, Byte gender, String phone, String phoneNumber, Byte marriageStatus, Byte militaryServiceStatus, LocalDate createdDate, LocalTime createdTime, String createdBy, LocalDate modifiedDate, LocalTime modifiedTime, String modifiedBy, Integer version) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.nationalCode = nationalCode;
        this.identityNumber = identityNumber;
        this.birthPlace = birthPlace;
        this.fatherName = fatherName;
        this.birthDate = birthDate;
        this.gender = gender;
        this.phone = phone;
        this.phoneNumber = phoneNumber;
        this.marriageStatus = marriageStatus;
        this.militaryServiceStatus = militaryServiceStatus;
        this.createdDate = createdDate;
        this.createdTime = createdTime;
        this.createdBy = createdBy;
        this.modifiedDate = modifiedDate;
        this.modifiedTime = modifiedTime;
        this.modifiedBy = modifiedBy;
        this.version = version;
    }

    public Long getId() {
        return id;
    }

    public Person setId(Long id) {
        this.id = id;
        return this;
    }

    public String getFirstName() {
        return firstName;
    }

    public Person setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public String getLastName() {
        return lastName;
    }

    public Person setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public String getNationalCode() {
        return nationalCode;
    }

    public Person setNationalCode(String nationalCode) {
        this.nationalCode = nationalCode;
        return this;
    }

    public String getIdentityNumber() {
        return identityNumber;
    }

    public Person setIdentityNumber(String identityNumber) {
        this.identityNumber = identityNumber;
        return this;
    }

    public String getBirthPlace() {
        return birthPlace;
    }

    public Person setBirthPlace(String birthPlace) {
        this.birthPlace = birthPlace;
        return this;
    }

    public String getFatherName() {
        return fatherName;
    }

    public Person setFatherName(String fatherName) {
        this.fatherName = fatherName;
        return this;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Person setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
        return this;
    }

    public Byte getGender() {
        return gender;
    }

    public Person setGender(Byte gender) {
        this.gender = gender;
        return this;
    }

    public String getPhone() {
        return phone;
    }

    public Person setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Person setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    public Byte getMarriageStatus() {
        return marriageStatus;
    }

    public Person setMarriageStatus(Byte marriageStatus) {
        this.marriageStatus = marriageStatus;
        return this;
    }

    public Byte getMilitaryServiceStatus() {
        return militaryServiceStatus;
    }

    public Person setMilitaryServiceStatus(Byte militaryServiceStatus) {
        this.militaryServiceStatus = militaryServiceStatus;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public Person setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public Person setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public Person setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    public Person setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
        return this;
    }

    public LocalTime getModifiedTime() {
        return modifiedTime;
    }

    public Person setModifiedTime(LocalTime modifiedTime) {
        this.modifiedTime = modifiedTime;
        return this;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public Person setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
        return this;
    }

    public Integer getVersion() {
        return version;
    }

    public Person setVersion(Integer version) {
        this.version = version;
        return this;
    }
}