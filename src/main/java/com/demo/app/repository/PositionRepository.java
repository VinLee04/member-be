package com.demo.app.repository;

import com.demo.app.dto.response.position.PositionRes;
import com.demo.app.entity.Position;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface PositionRepository extends JpaRepository<Position, Integer> {
    @Query(value = "SELECT * FROM Positions ORDER BY id DESC", nativeQuery = true)
    List<PositionRes> getAllForManagement();

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO Positions (name) VALUE (:name) ON DUPLICATE KEY UPDATE name = :name", nativeQuery = true)
    void createByName(@Param("name") String name);
}