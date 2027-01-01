package com.example.library.model.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "access_level_tbl")
@ToString
public class AccessLevel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "ACCESS_LEVEL_TITLE", columnDefinition = "nvarchar(50)", unique = true, nullable = false)
    @Size(min = 3, max = 50)
    @NotNull(message = "عنوان سطح دسترسی الزامی است")
    private String accessLevelTitle;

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

    public AccessLevel() {
    }

    public AccessLevel(Long id, String accessLevelTitle, LocalDate createdDate, LocalTime createdTime, String createdBy, LocalDate modifiedDate, LocalTime modifiedTime, String modifiedBy, Integer version) {
        this.id = id;
        this.accessLevelTitle = accessLevelTitle;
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

    public AccessLevel setId(Long id) {
        this.id = id;
        return this;
    }

    public String getAccessLevelTitle() {
        return accessLevelTitle;
    }

    public AccessLevel setAccessLevelTitle(String accessLevelTitle) {
        this.accessLevelTitle = accessLevelTitle;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public AccessLevel setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public AccessLevel setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public AccessLevel setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    public AccessLevel setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
        return this;
    }

    public LocalTime getModifiedTime() {
        return modifiedTime;
    }

    public AccessLevel setModifiedTime(LocalTime modifiedTime) {
        this.modifiedTime = modifiedTime;
        return this;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public AccessLevel setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
        return this;
    }

    public Integer getVersion() {
        return version;
    }

    public AccessLevel setVersion(Integer version) {
        this.version = version;
        return this;
    }
}