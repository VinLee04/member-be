package com.demo.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "ProgrammingTools")
@Entity
public class ProgrammingTool {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    Integer id;

    @Column(name = "name", nullable = false, unique = true, length = 50)
    String name;

    @Column(name = "description", length = 200)
    String description;

    @OneToOne
    @JoinColumn(name = "requester_id", referencedColumnName = "id")
    User requester;

    @Column(name = "is_accepted")
    Boolean isAccepted;
}