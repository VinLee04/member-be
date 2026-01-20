package com.demo.app.controller;

import com.demo.app.dto.common.ApiResponse;
import com.demo.app.dto.request.position.PositionReq;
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

    @GetMapping
    public ApiResponse<List<PositionRes>> getAllPositions() {
        return ApiResponse.<List<PositionRes>>builder().data(positionService.getAll()).build();
    }

    @PostMapping
    public ApiResponse<List<String>> createListPosition(@RequestBody PositionReq positionReq) {
        return ApiResponse.<List<String>>builder().data(positionService.createList(positionReq)).build();
    }

    @DeleteMapping
    public ApiResponse<List<String>> deleteListPosition(@RequestBody PositionReq positionReq) {
        return ApiResponse.<List<String>>builder().data(positionService.deleteList(positionReq)).build();
    }
}
