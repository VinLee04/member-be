package com.demo.app.dto.request.programming_tool;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProgrammingToolUpdateReq {
    int id;
    String name;
    String description;
    boolean isAccepted;
}
