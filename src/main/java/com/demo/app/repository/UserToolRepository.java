package com.demo.app.repository;

import com.demo.app.entity.UserAppTool;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserToolRepository extends JpaRepository<UserAppTool, Integer> {
}