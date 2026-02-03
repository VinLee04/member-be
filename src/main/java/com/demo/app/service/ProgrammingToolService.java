package com.demo.app.service;

import com.demo.app.dto.common.IntStringRes;
import com.demo.app.dto.request.programming_tool.ProgrammingToolCreationReq;
import com.demo.app.dto.request.programming_tool.ProgrammingToolUpdateReq;
import com.demo.app.dto.response.programming_tool.ProgrammingToolManagementRes;
import com.demo.app.dto.response.programming_tool.ProgrammingToolRes;
import com.demo.app.entity.ProgrammingTool;
import com.demo.app.entity.User;
import com.demo.app.exception.AppException;
import com.demo.app.exception.ErrorCode;
import com.demo.app.mapper.ProgrammingToolMapper;
import com.demo.app.repository.ProgrammingToolRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class ProgrammingToolService {

    ProgrammingToolRepository repo;
    ProgrammingToolMapper mapper;
    AuthService authService;

    public List<ProgrammingToolManagementRes> getAllManagement() {
        return repo.getAllProgrammingToolsManagement();
    }

    public List<IntStringRes> getListIdAndName() {
        return repo.getListIdAndName();
    }

    public ProgrammingToolRes createOne(ProgrammingToolCreationReq creationReq) {
        checkIfNameExisted(creationReq.getName());
        User requester = authService.getCurrentUserLogin();
        return mapper.entityToEntityRes(repo.save(mapper.entityCreationReqToEntity(creationReq, requester)));
    }

    public ProgrammingToolRes updateOne(ProgrammingToolUpdateReq updateReq) {
        // Make Later (chưa check name trùng với cái khác)

        ProgrammingTool programmingTool = getById(updateReq.getId());
        mapUpdateRequestToEntity(updateReq, programmingTool);

        return mapper.entityToEntityRes(repo.save(programmingTool));
    }

    public List<String> deleteList(List<Integer> programmingToolIds) {
        repo.deleteAllById(programmingToolIds);
        return repo.findAllById(programmingToolIds).stream().map(ProgrammingTool::getName).toList();
    }

    private void checkIfNameExisted(String name) {
        if (repo.existsByNameIgnoreCase(name)) {
            throw new AppException(ErrorCode.PROGRAMMING_TOOL_NAME_EXISTED);
        }
    }

    private ProgrammingTool getById(int id) {
        return repo.findById(id).orElseThrow(() -> new AppException(ErrorCode.PROGRAMMING_TOOL_NAME_EXISTED));
    }

    private void mapUpdateRequestToEntity(ProgrammingToolUpdateReq updateReq, ProgrammingTool entity) {
        entity.setName(updateReq.getName());
        entity.setDescription(updateReq.getDescription());
        entity.setIsAccepted(updateReq.isAccepted());
    }

    public void acceptListByIds(List<Integer> ids) {
        repo.acceptListByIds(ids);
    }

}
