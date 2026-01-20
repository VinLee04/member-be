package com.demo.app.service;

import com.demo.app.dto.request.app_tool.AppToolCreationReq;
import com.demo.app.dto.request.app_tool.AppToolUpdateReq;
import com.demo.app.dto.response.app_tool.AppToolResponse;
import com.demo.app.entity.AppTool;
import com.demo.app.exception.AppException;
import com.demo.app.exception.ErrorCode;
import com.demo.app.mapper.AppToolMapper;
import com.demo.app.repository.AppToolRepository;
import com.demo.app.type.DirNameEnum;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class AppToolService {

    AppToolRepository repo;
    AppToolMapper mapper;
    FileStorageService fileService;

    public List<AppToolResponse> getAll() {
        return repo.findAll(Sort.by("id").descending()).stream().map(mapper::entityToEntityRes).toList();
    }

    public AppToolResponse createAppTool(AppToolCreationReq req, MultipartFile logo) {
        checkAppToolAfterCreate(req);

        AppTool appTool = mapper.entityCreationReqToEntity(req);
        repo.save(appTool);

        if (logo != null) {
            appTool.setLogo(fileService.storeFileById(String.valueOf(appTool.getId()), logo, DirNameEnum.APP_TOOL_LOGO));
            repo.save(appTool);
        }

        return mapper.entityToEntityRes(appTool);
    }

    private void checkAppToolAfterCreate(AppToolCreationReq req) {
        if (repo.existsByNameIgnoreCase(req.getName())) {
            throw new AppException(ErrorCode.APP_TOOL_NAME_EXISTED);
        }
    }

    // the name can be duplicate, but validated in frontend
    public AppToolResponse updateAppTool(AppToolUpdateReq req, MultipartFile logo) {

        AppTool appTool = getById(req.getId());

        appTool.setName(req.getName());
        appTool.setDescription(req.getDescription());
        if (logo != null) {
            appTool.setLogo(fileService.storeFileById(String.valueOf(appTool.getId()), logo, DirNameEnum.APP_TOOL_LOGO));
        }

        return mapper.entityToEntityRes(repo.save(appTool));
    }


    public List<String> deleteListAppToolsByIds(List<Integer> listIdsReq) {
        repo.deleteAllById(listIdsReq);
        return repo.findAllById(listIdsReq).stream().map(AppTool::getName).toList();
    }

    private AppTool getById(Integer id) {
        return repo.findById(id).orElseThrow(() -> new AppException(ErrorCode.APP_TOOL_NOT_FOUND));
    }

//    public ProgrammingToolResponse createOne(ProgrammingToolCreationRequest creationRequest) {
//        checkIfNameExisted(creationRequest.getName());
//        return mapper.entityToEntityResponse(repo.save(mapper.entityCreationRequestToEntity(creationRequest)));
//    }

//    public List<String> deleteList(List<Integer> programmingToolIds) {
//        repo.deleteAllById(programmingToolIds);
//        return repo.findAllById(programmingToolIds).stream().map(ProgrammingTool::getName).toList();
//    }

//    private void checkIfNameExisted(String name) {
//        if (repo.existsByNameIgnoreCase(name)) {
//            throw new AppException(ErrorCode.PROGRAMMING_TOOL_NAME_EXISTED);
//        }
//    }


//    public List<ProgrammingToolResponse> createList(List<ProgrammingToolCreationRequest> creationRequests) {
//        List<ProgrammingTool> programmingTools = creationRequests.stream()
//                .map(mapper::entityCreationRequestToEntity)
//                .toList();
//
//        repo.saveAll(programmingTools);
//        return programmingTools.stream().map(mapper::entityToEntityResponse).toList();
//    }

}
