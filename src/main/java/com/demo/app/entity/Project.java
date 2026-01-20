package com.demo.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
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
@Table(name = "Projects")
@Entity
public class Project {
    @Id
    @Column(name = "id", nullable = false, length = 30)
    String id;

    @Column(name = "name", length = 50)
    String name;

    @Column(name = "description", length = 300)
    String description;

    @Column(name = "dark_logo", length = 30)
    String darkLogo;

    @Column(name = "light_logo", length = 30)
    String lightLogo;

    @Column(name = "status", length = 20)
    String status;

    @Column(name = "cre_dt")
    LocalDate creDt;

    @Column(name = "supporter_name", nullable = false, length = 40)
    String supporterName;

    @Column(name = "supporter_kakao", nullable = false, length = 20)
    String supporterKakao;

    @Column(name = "supporter_zalo", nullable = false, length = 12)
    String supporterZalo;

    @Column(name = "totalPage")
    short totalPage;

    @Column(name = "version", nullable = false, length = 7)
    String version;

    @Column(name = "url", nullable = false, length = 100)
    String url;

    @Column(name = "active")
    boolean active;


    @OneToMany(mappedBy = "project", fetch = FetchType.LAZY)
    List<ProjectProgrammingTool> projectProgrammingTools;
}