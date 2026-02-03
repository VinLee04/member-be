package com.demo.app.repository;

import com.demo.app.dto.response.user.UserShortInfoRes;
import com.demo.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> getUserById(String id);

//    List<User> getUserByUsername(String username);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query(value = "SELECT u.id, u.username, u.email, u.avatar FROM Users u WHERE u.department_id IS NULL AND u.department_accept_by IS NULL", nativeQuery = true)
    List<UserShortInfoRes> getAllShortInfoNotInDepartment();
}
