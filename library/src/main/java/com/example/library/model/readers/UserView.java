package com.example.library.model.readers;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Entity
@Immutable
@Table(name = "user_view")
public class UserView {

    //TODO : UseeView needs to be reconsidered again

    @Id
    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Size(max = 30)
    @NotNull
    @Column(name = "username", nullable = false, length = 30)
    private String username;

    @Size(max = 50)
    @NotNull
    @Column(name = "email", nullable = false, length = 50)
    private String email;

    @NotNull
    @Column(name = "person_id", nullable = false)
    private Long personId;

    @Size(max = 30)
    @NotNull
    @Column(name = "first_name", nullable = false, length = 30)
    private String firstName;

    @Size(max = 50)
    @NotNull
    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Size(max = 10)
    @NotNull
    @Column(name = "national_code", nullable = false, length = 10)
    private String nationalCode;

    @NotNull
    @Column(name = "role_id", nullable = false)
    private Long roleId;

    @Size(max = 50)
    @NotNull
    @Column(name = "role_fa_name", nullable = false, length = 50)
    private String roleFaName;

    @Size(max = 50)
    @NotNull
    @Column(name = "role_en_name", nullable = false, length = 50)
    private String roleEnName;

    @Column(name = "access_level_id")
    private Long accessLevelId;

    @Size(max = 50)
    @Column(name = "access_level_title", length = 50)
    private String accessLevelTitle;

    @NotNull
    @Column(name = "active_status", nullable = false)
    private Byte activeStatus;

    @NotNull
    @Column(name = "created_date", nullable = false)
    private LocalDate createdDate;

    @NotNull
    @Column(name = "created_time", nullable = false)
    private LocalTime createdTime;

    @Size(max = 30)
    @NotNull
    @Column(name = "created_by", nullable = false, length = 30)
    private String createdBy;
}