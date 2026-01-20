package com.demo.app.service;

import com.demo.app.dto.common.StringStringRes;
import com.demo.app.dto.response.project.ProjectManagementRes;
import com.demo.app.dto.response.project.ProjectRes;
import com.demo.app.entity.ProjectProgrammingTool;
import com.demo.app.mapper.ProjectMapper;
import com.demo.app.mapper.UserMapper;
import com.demo.app.repository.ProjectRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class ProjectService {

    UserMapper userMapper;
    ProjectMapper projectMapper;
    ProjectRepository repo;

    public List<ProjectRes> getAllProjectsForMember() {
        return repo.findAll().stream().map(p -> {
            ProjectRes res = projectMapper.entityToEntityRes(p);


            res.setTotalMember(repo.getTotalUsersByProjectId(p.getId()));
            res.setTotalDeveloper(repo.getTotalDevelopersByProjectId(p.getId()));
            return res;
        }).toList();
    }

    public List<ProjectManagementRes> getAllProjectsForManagement() {
        return repo.findAll().stream().map(p -> {
            ProjectManagementRes res = projectMapper.entityToEntityManagementRes(p);

            res.setMainProgrammingTools(p.getProjectProgrammingTools()
                    .stream()
                    .filter(ProjectProgrammingTool::isMain)
                    .map(ppt -> ppt.getProgrammingTool().getName())
                    .toList());

            res.setMembers(repo.getUsersByProjectId(p.getId())
                    .stream()
                    .map(u -> userMapper.toUserProjectManagementSubRes(u, p.getId()))
                    .toList());

            return res;
        }).toList();
    }

    public List<StringStringRes> getListIdAndNameWhenActive() {
        return repo.getAllIdAndNameWhenActive();
    }
}
