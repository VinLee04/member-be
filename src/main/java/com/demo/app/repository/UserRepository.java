package com.demo.app.repository;

import com.demo.app.entity.Department;
import com.demo.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> getUserById(String id);

//    List<User> getUserByUsername(String username);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

}
