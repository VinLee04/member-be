package com.demo.app.dto.response.app_tool;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AppToolResponse {
    int id;
    String name;
    String description;
    String logo;
}
