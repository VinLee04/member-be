package com.demo.app.dto.response.app_tool;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AppToolShortInfoWithLogoRes {
    int id;
    String name;
    String logo;
}
