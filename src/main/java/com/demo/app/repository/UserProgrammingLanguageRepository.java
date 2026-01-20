package com.demo.app.repository;

import com.demo.app.entity.UserProgrammingTool;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProgrammingLanguageRepository extends JpaRepository<UserProgrammingTool, Integer> {
}