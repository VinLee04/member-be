package com.demo.app.controller;

import com.demo.app.dto.common.ApiResponse;
import com.demo.app.dto.request.position.PositionCreationReq;
import com.demo.app.dto.response.position.PositionRes;
import com.demo.app.service.PositionService;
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
@RequestMapping("/positions")
public class PositionController {

    // JUST create or delete LIST
    // The position name is the identity key exp: id = Web Developer

    PositionService positionService;

    @GetMapping("/management")
    public ApiResponse<List<PositionRes>> getAllPositions() {
        return ApiResponse.<List<PositionRes>>builder().data(positionService.getAll()).build();
    }

    @PostMapping
    public ApiResponse<List<String>> createListPosition(@RequestBody List<String> positionCreationReq) {
        return ApiResponse.<List<String>>builder().data(positionService.createList(positionCreationReq)).build();
    }

    @DeleteMapping
    public ApiResponse<Void> deleteListPosition(@RequestBody List<Integer> positionIds) {
        positionService.deleteList(positionIds);
        return ApiResponse.<Void>builder().build();
    }
}
