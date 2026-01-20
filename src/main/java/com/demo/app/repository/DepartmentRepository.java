package com.demo.app.repository;

import com.demo.app.dto.common.IntStringRes;
import com.demo.app.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    @Query(value = "SELECT up.project_id FROM Users u JOIN UserProjects up ON u.id = up.user_id WHERE u.department_id = ?1 GROUP BY up.project_id", nativeQuery = true)
    List<String> getTotalProjectFromDepartmentId(int departmentId);

    List<Department> findAllByActiveTrue();

    @Query(value = "SELECT d.id, d.name FROM Departments d WHERE d.active = 1",nativeQuery = true)
    List<IntStringRes> getAllIdAndNameWhenActive();
}