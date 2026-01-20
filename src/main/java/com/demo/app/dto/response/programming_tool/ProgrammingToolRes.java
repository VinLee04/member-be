package com.demo.app.dto.response.programming_tool;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import static lombok.AccessLevel.PRIVATE;

@Getter
@Setter
@FieldDefaults(level = PRIVATE)
public class ProgrammingToolRes {
    int id;
    String name;
    String description;
}
