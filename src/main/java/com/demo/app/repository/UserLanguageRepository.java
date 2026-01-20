package com.demo.app.repository;

import com.demo.app.entity.UserLanguage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserLanguageRepository extends JpaRepository<UserLanguage, Integer> {

//    @Query("SELECT new com.demo.app.dto.response.user.UserLanguageResponse(ul.languages, l.name language, ul.level, ul.description) FROM UserLanguage ul WHERE ul.user_id = :userId")
//    List<UserLanguageResponse> getUserLanguagesByUserId(String userId);
}