package com.demo.app.dto.response.programming_tool;

import com.demo.app.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import static lombok.AccessLevel.PRIVATE;

@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = PRIVATE)
public class ProgrammingToolRes {
    int id;
    String name;
    String description;
    boolean isAccepted;
    String requesterId;
    String requesterName;
    String requesterAvatar;
}
