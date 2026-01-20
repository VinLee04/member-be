package com.demo.app.service;

import com.demo.app.dto.request.programming_tool.ProgrammingToolCreationReq;
import com.demo.app.dto.request.programming_tool.ProgrammingToolUpdateReq;
import com.demo.app.dto.response.programming_tool.ProgrammingToolRes;
import com.demo.app.entity.ProgrammingTool;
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

    public List<ProgrammingToolRes> getAll() {
        return repo.findAll().stream().map(mapper::entityToEntityRes).toList();
    }

    public ProgrammingToolRes createOne(ProgrammingToolCreationReq creationReq) {
        checkIfNameExisted(creationReq.getName());
        return mapper.entityToEntityRes(repo.save(mapper.entityCreationReqToEntity(creationReq)));
    }

    public ProgrammingToolRes updateOne(ProgrammingToolUpdateReq updateReq) {
        // Make Later (chưa check name trùng với cái khác)
        return mapper.entityToEntityRes(repo.save(mapper.entityUpdateReqToEntity(updateReq)));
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


    public List<ProgrammingToolRes> createList(List<ProgrammingToolCreationReq> creationRequests) {
        List<ProgrammingTool> programmingTools = creationRequests.stream()
                .map(mapper::entityCreationReqToEntity)
                .toList();

        repo.saveAll(programmingTools);
        return programmingTools.stream().map(mapper::entityToEntityRes).toList();
    }

}
