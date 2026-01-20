package com.demo.app.repository;

import com.demo.app.entity.AppTool;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppToolRepository extends JpaRepository<AppTool, Integer> {

    boolean existsByNameIgnoreCase(String name);
}