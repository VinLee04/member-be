package com.demo.app.mapper;

import com.demo.app.dto.response.project.ProjectManagementRes;
import com.demo.app.dto.response.project.ProjectRes;
import com.demo.app.entity.Project;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    // missing totalMember, totalDeveloper
    ProjectRes entityToEntityRes(Project project);

    ProjectManagementRes entityToEntityManagementRes(Project project);
}
