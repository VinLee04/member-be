package com.demo.app.entity;

import com.demo.app.type.UserLoginType;
import com.demo.app.type.UserStatus;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "Users", indexes = {@Index(name = "email", columnList = "email", unique = true)})
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, length = 30)
    String id;

    @Column(name = "username", length = 40)
    String username;

    @Column(name = "email", nullable = false, length = 50)
    String email;

    @Column(name = "password", length = 100)
    String password;

    @Column(name = "age")
    Integer age;

    @Column(name = "avatar", length = 30)
    String avatar;

    @Column(name = "gender")
    Boolean gender;

    @Column(name = "bio", length = 200)
    String bio;

    @Column(name = "status", length = 20)
    @Enumerated(EnumType.STRING)
    UserStatus status;

    @Column(name = "join_dt")
    LocalDate joinDt;

    @Column(name = "kakao", length = 50)
    String kakao;

    @Column(name = "manager", length = 30)
    String manager;

    @ManyToOne
    @JoinColumn(name = "role_id")
    Role role;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = true)
    @JsonBackReference
    Department department;

    @Column(name = "verify_cd", length = 6)
    String verifyCd;

    @Column(name = "ref_token", length = 100)
    String refToken;

    @Column(name = "provider_u_id", length = 50)
    String providerUId;

    @Column(name = "login_type", length = 10)
    @Enumerated(EnumType.STRING)
    UserLoginType loginType;

    @Column(name = "cre_dt")
    LocalDate creDt;

    @Column(name = "enable")
    Boolean enable;

    @Column(name = "active")
    Boolean active;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    @JsonBackReference
    List<UserLanguage> userLanguages;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    @JsonBackReference
    List<UserPosition> userPositions;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    @JsonBackReference
    List<UserAppTool> userAppTools;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    @JsonBackReference
    List<UserProgrammingTool> userProgrammingTools;

//    @OneToMany(mappedBy = "requester", fetch = FetchType.LAZY)
//    @JsonBackReference
//    List<ProgrammingTool> programmingTools;
//
//    @OneToMany(mappedBy = "requester", fetch = FetchType.LAZY)
//    @JsonBackReference
//    List<AppTool> appTools;

    @Column(name = "department_accept_by", length = 40)
    String departmentAcceptBy;

}