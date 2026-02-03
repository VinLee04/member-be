package com.demo.app.controller;

import com.demo.app.dto.common.ApiResponse;
import com.demo.app.dto.common.StringStringRes;
import com.demo.app.dto.response.project.ProjectManagementRes;
import com.demo.app.dto.response.project.ProjectRes;
import com.demo.app.service.ProjectService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RequestMapping("/projects")
public class ProjectController {

    ProjectService service;

    @GetMapping
    public ApiResponse<List<ProjectRes>> getAllForLeader() {
        return ApiResponse.<List<ProjectRes>>builder().data(service.getAllProjectsForMember()).build();
    }

    @GetMapping("/management")
    public ApiResponse<List<ProjectManagementRes>> getAllManagement() {
        return ApiResponse.<List<ProjectManagementRes>>builder().data(service.getAllProjectsForManagement()).build();
    }

    @GetMapping("/key")
    public ApiResponse<List<StringStringRes>> getListIdAndNameWhenActive() {
        return ApiResponse.<List<StringStringRes>>builder().data(service.getListIdAndNameWhenActive()).build();
    }
    
}

