package com.example.library.model.dtos.response;

import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;

@ToString
public class AccessLevelResponseDto {
    private Long id;
    private String accessLevelTitle;
    private LocalDate createdDate;
    private LocalTime createdTime;
    private String createdBy;
    private LocalDate modifiedDate;
    private LocalTime modifiedTime;
    private String modifiedBy;
    private Integer version;

    public AccessLevelResponseDto() {
    }

    public Long getId() {
        return id;
    }

    public AccessLevelResponseDto setId(Long id) {
        this.id = id;
        return this;
    }

    public String getAccessLevelTitle() {
        return accessLevelTitle;
    }

    public AccessLevelResponseDto setAccessLevelTitle(String accessLevelTitle) {
        this.accessLevelTitle = accessLevelTitle;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public AccessLevelResponseDto setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public AccessLevelResponseDto setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public AccessLevelResponseDto setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    public AccessLevelResponseDto setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
        return this;
    }

    public LocalTime getModifiedTime() {
        return modifiedTime;
    }

    public AccessLevelResponseDto setModifiedTime(LocalTime modifiedTime) {
        this.modifiedTime = modifiedTime;
        return this;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public AccessLevelResponseDto setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
        return this;
    }

    public Integer getVersion() {
        return version;
    }

    public AccessLevelResponseDto setVersion(Integer version) {
        this.version = version;
        return this;
    }
}