package com.demo.app.controller;

import com.demo.app.dto.common.ApiResponse;
import com.demo.app.dto.request.language.LanguageCreationReq;
import com.demo.app.dto.response.language.LanguageRes;
import com.demo.app.service.LanguageService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RequestMapping("/languages")
public class LanguageController {

    // JUST create or delete LIST
    // The language name is the identity key exp: id = Vietnam

    LanguageService service;

    @GetMapping
    public ApiResponse<List<LanguageRes>> getAllLanguages() {
        return ApiResponse.<List<LanguageRes>>builder().data(service.getAll()).build();
    }

    @PostMapping
    public ApiResponse<List<LanguageRes>> createListLanguages(@RequestBody List<LanguageCreationReq> languageCreationReqs) {
        return ApiResponse.<List<LanguageRes>>builder().data(service.createList(languageCreationReqs)).build();
    }

    @DeleteMapping
    public ApiResponse<List<String>> deleteListLanguagesByIds(@RequestBody List<String> listIdsReq) {
        return ApiResponse.<List<String>>builder().data(service.deleteList(listIdsReq)).build();
    }
}
