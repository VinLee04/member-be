package com.demo.app.repository;

import com.demo.app.entity.UserProject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProjectRepository extends JpaRepository<UserProject, Integer> {
}