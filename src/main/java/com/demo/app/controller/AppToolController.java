package com.demo.app.controller;

import com.demo.app.dto.common.ApiResponse;
import com.demo.app.dto.common.IntStringRes;
import com.demo.app.dto.request.app_tool.AppToolCreationReq;
import com.demo.app.dto.request.app_tool.AppToolUpdateReq;
import com.demo.app.dto.response.app_tool.AppToolManagementRes;
import com.demo.app.dto.response.app_tool.AppToolResponse;
import com.demo.app.dto.response.app_tool.AppToolShortInfoWithLogoRes;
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

    @GetMapping("/management")
    public ApiResponse<List<AppToolManagementRes>> getAllAppTools() {
        return ApiResponse.<List<AppToolManagementRes>>builder().data(service.getAllManagement()).build();
    }

    @GetMapping("/key")
    public ApiResponse<List<IntStringRes>> getListIdAndName() {
        return ApiResponse.<List<IntStringRes>>builder().data(service.getListIdAndName()).build();
    }

    @GetMapping("/key-logo")
    public ApiResponse<List<AppToolShortInfoWithLogoRes>> getListIdAndNameAndLogo() {
        return ApiResponse.<List<AppToolShortInfoWithLogoRes>>builder().data(service.getListIdAndNameAndLogo()).build();
    }

    @PostMapping
    public ApiResponse<AppToolResponse> create(@ModelAttribute AppToolCreationReq creationReq, @RequestParam(required = false) MultipartFile logo) {
        return ApiResponse.<AppToolResponse>builder().data(service.createAppTool(creationReq, logo)).build();
    }

    @PutMapping
    public ApiResponse<AppToolResponse> update(@ModelAttribute AppToolUpdateReq updateReq, @RequestParam(required = false) MultipartFile logo) {
        return ApiResponse.<AppToolResponse>builder().data(service.updateAppTool(updateReq, logo)).build();
    }

    @PutMapping("/accept")
    public ApiResponse<Void> acceptListByIds(@RequestBody List<Integer> ids) {
        service.acceptListByIds(ids);
        return ApiResponse.<Void>builder().build();
    }

    @DeleteMapping
    public ApiResponse<List<String>> deleteList(@RequestBody List<Integer> listIdsReq) {
        return ApiResponse.<List<String>>builder().data(service.deleteListAppToolsByIds(listIdsReq)).build();
    }

}