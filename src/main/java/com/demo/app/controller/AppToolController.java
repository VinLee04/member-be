package com.demo.app.controller;

import com.demo.app.dto.common.ApiResponse;
import com.demo.app.dto.request.app_tool.AppToolCreationReq;
import com.demo.app.dto.request.app_tool.AppToolUpdateReq;
import com.demo.app.dto.response.app_tool.AppToolResponse;
import com.demo.app.service.AppToolService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RequestMapping("/app-tools")
public class AppToolController {

    AppToolService service;

    @GetMapping
    public ApiResponse<List<AppToolResponse>> getAllAppTools() {
        return ApiResponse.<List<AppToolResponse>>builder().data(service.getAll()).build();
    }

    @PostMapping
    public ApiResponse<AppToolResponse> create(@ModelAttribute AppToolCreationReq creationReq, @RequestParam(required = false) MultipartFile logo) {
        return ApiResponse.<AppToolResponse>builder().data(service.createAppTool(creationReq, logo)).build();
    }

    @PutMapping
    public ApiResponse<AppToolResponse> update(@ModelAttribute AppToolUpdateReq updateReq, @RequestParam(required = false) MultipartFile logo) {
        return ApiResponse.<AppToolResponse>builder().data(service.updateAppTool(updateReq, logo)).build();
    }

    @DeleteMapping
    public ApiResponse<List<String>> deleteList(@RequestBody List<Integer> listIdsReq) {
        return ApiResponse.<List<String>>builder().data(service.deleteListAppToolsByIds(listIdsReq)).build();
    }


}
