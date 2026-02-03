package com.demo.app.service;

import com.demo.app.dto.common.IntStringRes;
import com.demo.app.dto.request.app_tool.AppToolCreationReq;
import com.demo.app.dto.request.app_tool.AppToolUpdateReq;
import com.demo.app.dto.response.app_tool.AppToolManagementRes;
import com.demo.app.dto.response.app_tool.AppToolResponse;
import com.demo.app.dto.response.app_tool.AppToolShortInfoWithLogoRes;
import com.demo.app.entity.AppTool;
import com.demo.app.entity.User;
import com.demo.app.exception.AppException;
import com.demo.app.exception.ErrorCode;
import com.demo.app.mapper.AppToolMapper;
import com.demo.app.repository.AppToolRepository;
import com.demo.app.type.DirNameEnum;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class AppToolService {

    AppToolRepository repo;
    AppToolMapper mapper;
    AuthService authService;
    FileStorageService fileService;

    public List<AppToolManagementRes> getAllManagement() {
        return repo.getAllAppToolsManagement();
    }

    public AppToolResponse createAppTool(AppToolCreationReq req, MultipartFile logo) {
        checkAppToolAfterCreate(req);
        User requester = authService.getCurrentUserLogin();

        AppTool appTool = mapper.entityCreationReqToEntity(req, requester);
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

        mapEntityUpdateRequestToEntity(req, appTool);
        if (logo != null) {
            appTool.setLogo(fileService.storeFileById(String.valueOf(appTool.getId()), logo, DirNameEnum.APP_TOOL_LOGO));
        }

        return mapper.entityToEntityRes(repo.save(appTool));
    }

    private void mapEntityUpdateRequestToEntity(AppToolUpdateReq req, AppTool appTool) {
        appTool.setName(req.getName());
        appTool.setDescription(req.getDescription());
        appTool.setIsAccepted(req.isAccepted());
    }

    public List<String> deleteListAppToolsByIds(List<Integer> listIdsReq) {
        repo.getListLogosByIds(listIdsReq).forEach(fileService::deleteFileByPath);
        repo.deleteAllById(listIdsReq);
        return repo.findAllById(listIdsReq).stream().map(AppTool::getName).toList();
    }

    private AppTool getById(Integer id) {
        return repo.findById(id).orElseThrow(() -> new AppException(ErrorCode.APP_TOOL_NOT_FOUND));
    }

    public List<IntStringRes> getListIdAndName() {
        return repo.getListIdAndName();
    }

    public List<AppToolShortInfoWithLogoRes> getListIdAndNameAndLogo() {
        return repo.getListIdAndNameAndLogo();
    }

    public void acceptListByIds(List<Integer> ids) {
        repo.acceptListByIds(ids);
    }

}
