package com.demo.app.repository;

import com.demo.app.entity.ProgrammingTool;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProgrammingToolRepository extends JpaRepository<ProgrammingTool, Integer> {
    boolean existsByNameIgnoreCase(String name);
}