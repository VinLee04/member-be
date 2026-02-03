package com.demo.app.dto.request.app_tool;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import static lombok.AccessLevel.PRIVATE;

@Getter
@Setter
@FieldDefaults(level = PRIVATE)
public class AppToolUpdateReq {
    int id;
    String name;
    String description;
    boolean isAccepted;
}
