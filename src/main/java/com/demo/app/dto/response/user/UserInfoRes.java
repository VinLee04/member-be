package com.demo.app.dto.response.user;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserInfoRes {
    String id;
    String username;
    String email;
    short age;
    String avatar;
    boolean gender;
    String bio;
    String status;
    String joinDt;
    String kakao;
    String manager;
    boolean active;
    String department;

    String role;

    List<UserPositionRes> positions;
    List<UserLanguageRes> languages;

//    List<UserLanguage> userLanguages;
//    List<UserPosition> userPositions;

}