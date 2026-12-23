package com.example.library.model.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.ToString;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user_tbl")
@ToString
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "USER_NAME", columnDefinition = "varchar(30)", nullable = false, unique = true)
    @NotNull(message = "نام کاربری الزامی است")
    @Pattern(regexp = "^[a-zA-Z0-9._-]{3,30}$", message = "نام کاربری باید ۳ تا ۲۰ کاراکتر و شامل حروف انگلیسی، اعداد، نقطه، زیرخط یا خط تیره باشد")
    private String username;

    @Column(name = "PASSWORD", columnDefinition = "varchar(200)", nullable = false)
    @NotNull(message = "گذرواژه الزامی است")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,200}$", message = "رمز عبور باید حداقل ۸ کاراکتر و شامل حروف بزرگ، کوچک، عدد و کاراکتر خاص باشد")
    private String password;

    @Column(name = "EMAIL", columnDefinition = "varchar(50)", nullable = false,  unique = true)
    @Email(message = "ساختار ایمیل معتبر نیست")
    @NotNull(message = "ایمیل الزامی است")
    @Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", message = "ساختار ایمیل معتبر نیست")
    private String email;

    @Column(name = "ACTIVE_STATUS", nullable = false)
    @NotNull(message = "وضعیت فعال الزامی است")
    private Byte activeStatus;

    @OneToOne
    @JoinColumn(name = "PERSON_ID", referencedColumnName = "id")
    private Person person;

    @ManyToMany(cascade = CascadeType.MERGE)
    @JoinTable(name = "user_role_tbl", joinColumns = @JoinColumn(name = "USER_ID", referencedColumnName = "id",
    foreignKey = @ForeignKey(name = "FK_USER_ID")), inverseJoinColumns = @JoinColumn(name = "ROLE_ID", referencedColumnName = "id",
    foreignKey = @ForeignKey(name = "FK_ROLE_ID")))
    private List<Role> roles = new ArrayList<>();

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

    public User() {
    }

    public User(Long id, String username, String password, String email, Byte activeStatus, Person person, LocalDate createdDate, LocalTime createdTime, String createdBy, LocalDate modifiedDate, LocalTime modifiedTime, String modifiedBy, Integer version) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.activeStatus = activeStatus;
        this.person = person;
        this.createdDate = createdDate;
        this.createdTime = createdTime;
        this.createdBy = createdBy;
        this.modifiedDate = modifiedDate;
        this.modifiedTime = modifiedTime;
        this.modifiedBy = modifiedBy;
        this.version = version;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public User setRoles(List<Role> roles) {
        this.roles = roles;
        return this;
    }

    public Byte getActiveStatus() {
        return activeStatus;
    }

    public User setActiveStatus(Byte activeStatus) {
        this.activeStatus = activeStatus;
        return this;
    }

    public Long getId() {
        return id;
    }

    public User setId(Long id) {
        this.id = id;
        return this;
    }

    public String getUsername() {
        return username;
    }

    public User setUsername(String username) {
        this.username = username;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public User setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public User setEmail(String email) {
        this.email = email;
        return this;
    }

    public Person getPerson() {
        return person;
    }

    public User setPerson(Person person) {
        this.person = person;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public User setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public LocalTime getCreatedTime() {
        return createdTime;
    }

    public User setCreatedTime(LocalTime createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public User setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    public User setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
        return this;
    }

    public LocalTime getModifiedTime() {
        return modifiedTime;
    }

    public User setModifiedTime(LocalTime modifiedTime) {
        this.modifiedTime = modifiedTime;
        return this;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public User setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
        return this;
    }

    public Integer getVersion() {
        return version;
    }

    public User setVersion(Integer version) {
        this.version = version;
        return this;
    }
}