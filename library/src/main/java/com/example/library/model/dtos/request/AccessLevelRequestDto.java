package com.example.library.model.dtos.request;

import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;

@ToString
public class AccessLevelRequestDto {
    private Long id;
    private String accessLevelTitle;
    private LocalDate createdDate;
    private LocalTime createdTime;
    private String createdBy;
    private LocalDate modifiedDate;
    private LocalTime modifiedTime;
    private String modifiedBy;
    private Integer version;

    public AccessLevelRequestDto() {
    }

    public Long getId() {
        return id;
    }

    public AccessLevelRequestDto setId(Long id) {
        this.id = id;
        return this;
    }

    public String getAccessLevelTitle() {
        return accessLevelTitle;
    }

    public AccessLevelRequestDto setAccessLevelTitle(String accessLevelTitle) {
        this.accessLevelTitle = accessLevelTitle;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public AccessLevelRequestDto setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public AccessLevelRequestDto setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public AccessLevelRequestDto setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    public AccessLevelRequestDto setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
        return this;
    }

    public LocalTime getModifiedTime() {
        return modifiedTime;
    }

    public AccessLevelRequestDto setModifiedTime(LocalTime modifiedTime) {
        this.modifiedTime = modifiedTime;
        return this;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public AccessLevelRequestDto setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
        return this;
    }

    public Integer getVersion() {
        return version;
    }

    public AccessLevelRequestDto setVersion(Integer version) {
        this.version = version;
        return this;
    }
}