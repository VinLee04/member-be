package com.demo.app.repository;

import com.demo.app.dto.common.StringStringRes;
import com.demo.app.entity.Project;
import com.demo.app.entity.User;
import com.demo.app.type.UserProjectRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, String> {
    @Query(value = "SELECT up.assigned_role FROM Projects p JOIN UserProjects up ON p.id = up.project_id JOIN Users u ON up.user_id = u.id WHERE p.id = ?1 AND u.id = ?2", nativeQuery = true)
    List<UserProjectRole> getUserProjectRolesByUserIdAndProjectId(String projectId, String userId);

    @Query(value = "SELECT COUNT(DISTINCT up.user_id) FROM Projects p JOIN UserProjects up ON p.id = up.project_id WHERE p.id = ?1 AND up.assigned_role <> 'MEMBER'", nativeQuery = true)
    short getTotalDevelopersByProjectId(String projectId);

    @Query(value = "SELECT COUNT(DISTINCT up.user_id) FROM Projects p JOIN UserProjects up ON p.id = up.project_id WHERE p.id = ?1", nativeQuery = true)
    short getTotalUsersByProjectId(String projectId);

    @Query(value = "SELECT COUNT(DISTINCT up.project_id) FROM Users u JOIN UserProjects up ON u.id = up.user_id WHERE u.id = ?1", nativeQuery = true)
    short getTotalProjectByUserId(String userId);

    @Query(value = "SELECT u.* FROM Projects p JOIN UserProjects up ON p.id = up.project_id JOIN Users u ON up.user_id = u.id WHERE p.id = ?1 GROUP BY u.id", nativeQuery = true)
    List<User> getUsersByProjectId(String projectId);

    @Query(value = "SELECT p.id, p.name FROM Projects p WHERE p.active = 1", nativeQuery = true)
    List<StringStringRes> getAllIdAndNameWhenActive();
}