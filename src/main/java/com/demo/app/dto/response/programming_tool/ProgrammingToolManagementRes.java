package com.demo.app.dto.response.programming_tool;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProgrammingToolManagementRes {
    int id;
    String name;
    String description;
    String status;
    String requesterId;
    String requesterName;
    String requesterAvatar;
    long totalUsage;
}
