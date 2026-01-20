package com.demo.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "Departments", indexes = {@Index(name = "name", columnList = "name", unique = true)})
@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    Integer id;

    @Column(name = "name", nullable = false, length = 40)
    String name;

    @Column(name = "description", nullable = false, length = 150)
    String description;

    @Column(name = "leader_id", nullable = false, length = 40)
    String leaderId;

    @Column(name = "leader_name", nullable = false, length = 20)
    String leaderName;

    @Column(name = "leader_avatar", nullable = false, length = 20)
    String leaderAvatar;

    @Column(name = "active")
    boolean active;

    @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
    List<User> users;


}