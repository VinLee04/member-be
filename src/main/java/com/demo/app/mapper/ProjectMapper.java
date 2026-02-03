package com.demo.app.mapper;

import com.demo.app.dto.response.project.ProjectManagementRes;
import com.demo.app.dto.response.project.ProjectRes;
import com.demo.app.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    // missing totalMember, totalDeveloper
    @Mapping(target = "totalDeveloper", ignore = true)
    @Mapping(target = "totalMember", ignore = true)
    ProjectRes entityToEntityRes(Project project);

    @Mapping(target = "members", ignore = true)
    @Mapping(target = "mainProgrammingTools", ignore = true)
    ProjectManagementRes entityToEntityManagementRes(Project project);
}
