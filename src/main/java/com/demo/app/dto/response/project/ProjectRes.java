package com.demo.app.dto.response.project;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectRes {
   String id;
   String name;
   String description;
   String darkLogo;
   String lightLogo;
   String status;
   LocalDate creDt;
   String supporterName;
   String supporterKakao;
   String supporterZalo;
   short totalPage;
   String version;
   String url;

   short totalMember;
   short totalDeveloper;
}
