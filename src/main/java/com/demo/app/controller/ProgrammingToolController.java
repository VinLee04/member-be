package com.demo.app.controller;

import com.demo.app.dto.common.ApiResponse;
import com.demo.app.dto.request.programming_tool.ProgrammingToolCreationReq;
import com.demo.app.dto.request.programming_tool.ProgrammingToolUpdateReq;
import com.demo.app.dto.response.programming_tool.ProgrammingToolRes;
import com.demo.app.service.ProgrammingToolService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RequestMapping("/programming-tools")
public class ProgrammingToolController {
    ProgrammingToolService service;

    @GetMapping
    public ApiResponse<List<ProgrammingToolRes>> getAllProgrammingTools() {
        return ApiResponse.<List<ProgrammingToolRes>>builder().data(service.getAll()).build();
    }

    @PostMapping
    public ApiResponse<ProgrammingToolRes> createOneProgrammingTool(@RequestBody ProgrammingToolCreationReq creationReq) {
        return ApiResponse.<ProgrammingToolRes>builder().data(service.createOne(creationReq)).build();
    }

    @PutMapping
    public ApiResponse<ProgrammingToolRes> updateOneProgrammingTool(@RequestBody ProgrammingToolUpdateReq updateReq) {
        return ApiResponse.<ProgrammingToolRes>builder().data(service.updateOne(updateReq)).build();
    }

    @DeleteMapping
    public ApiResponse<List<String>> deleteListProgrammingToolByIds(@RequestBody List<Integer> programmingToolIds) {
        return ApiResponse.<List<String>>builder().data(service.deleteList(programmingToolIds)).build();
    }


//    @PostMapping
//    public ApiResponse<List<ProgrammingToolResponse>> createListLanguages(@RequestBody List<ProgrammingToolCreationRequest> creationRequests) {
//        return ApiResponse.<List<ProgrammingToolResponse>>builder().data(programmingToolService.createList(creationRequests)).build();
//    }
}
