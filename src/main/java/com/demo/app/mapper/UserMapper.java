package com.demo.app.mapper;

import com.demo.app.dto.response.user.UserInfoRes;
import com.demo.app.dto.response.user.UserLanguageRes;
import com.demo.app.dto.response.user.UserManagementRes;
import com.demo.app.dto.response.user.UserManagementSubRes;
import com.demo.app.dto.response.user.UserPositionRes;
import com.demo.app.dto.response.user.UserProjectManagementSubRes;
import com.demo.app.dto.response.user.UserRegisterRes;
import com.demo.app.dto.response.user.UserReturnJwt;
import com.demo.app.entity.User;
import com.demo.app.entity.UserLanguage;
import com.demo.app.entity.UserPosition;
import com.demo.app.repository.ProjectRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class UserMapper {

    @Autowired
    ProjectRepository projectRepository;

    @Mapping(target = "role", source = "role.name")
    @Mapping(target = "department", source = "department.name")
    @Mapping(target = "joinDt", source = "joinDt", dateFormat = "yyyy/MM/dd")
    @Mapping(target = "languages", expression = "java(getUserLanguagesByUser(u))")
    @Mapping(target = "positions", expression = "java(getUserPositionsByUser(u))")
    public abstract UserInfoRes toUserInfoRes(User u);

    public List<UserLanguageRes> getUserLanguagesByUser(User u) {
        return u.getUserLanguages().stream().map(UserLanguage::toUserLanguageResponse).toList();
    }

    public List<UserPositionRes> getUserPositionsByUser(User u) {
        return u.getUserPositions().stream().map(UserPosition::toUserPositionResponse).toList();
    }

    public UserManagementSubRes toUserManagementSubRes(User u) {
        List<UserLanguage> userLanguages = u.getUserLanguages()
                .stream()
                .filter(l -> l.getLevel() != null && l.getLevel().equals("Nationality"))
                .toList();

        boolean isNationalitySelected = !userLanguages.isEmpty();

        return UserManagementSubRes.builder()
                .id(u.getId())
                .username(u.getUsername())
                .email(u.getEmail())
                .avatar(u.getAvatar())
                .kakao(u.getKakao())
                .role(u.getRole().getName())
                .gender(u.getGender())
                .status(u.getStatus())
                .joinDt(u.getJoinDt())
                .department(u.getDepartment().getName())
                .active(u.getActive())

                .nationality(isNationalitySelected ? userLanguages.get(0).getLanguage().getId() : "")
                .flag(isNationalitySelected ? userLanguages.get(0).getLanguage().getFlag() : "")
                .build();
    }

    public UserManagementRes toUserManagementRes(User u) {
        List<UserLanguage> userLanguages = u.getUserLanguages()
                .stream()
                .filter(l -> l.getLevel() != null && l.getLevel().equals("Nationality"))
                .toList();

        boolean isNationalitySelected = !userLanguages.isEmpty();

        return UserManagementRes.builder()
                .id(u.getId())
                .username(u.getUsername())
                .email(u.getEmail())
                .avatar(u.getAvatar())
                .kakao(u.getKakao())
                .role(u.getRole().getName())
                .gender(u.getGender())
                .status(u.getStatus())
                .joinDt(u.getJoinDt())
                .department(u.getDepartment().getName())
                .active(u.getActive())

                .nationality(isNationalitySelected ? userLanguages.get(0).getLanguage().getId() : "")
                .flag(isNationalitySelected ? userLanguages.get(0).getLanguage().getFlag() : "")

                .positions(u.getUserPositions().stream().map(p -> p.getPosition().getName()).toList())
                .totalAppTool((short) u.getUserAppTools().stream().map(at -> at.getAppTool().getName()).count())
                .totalProgrammingTool((short) u.getUserProgrammingTools().stream().map(pt -> pt.getProgrammingTool().getName()).count())
                .totalProject(projectRepository.getTotalProjectByUserId(u.getId()))
                .languages(u.getUserLanguages().stream().map(ul -> ul.getLanguage().getId()).toList())

                // Make later (.totalTask)

//                .languages(u.getUserLanguages()
//                        .stream()
//                        .filter(ul -> !ul.getLevel().equals("Nationality"))
//                        .map(ul -> ul.getLanguage().getId())
//                        .toList())
                .build();
    }

    public UserProjectManagementSubRes toUserProjectManagementSubRes(User u, String projectId) {
        List<UserLanguage> userLanguages = u.getUserLanguages()
                .stream()
                .filter(l -> l.getLevel() != null && l.getLevel().equals("Nationality"))
                .toList();

        boolean isNationalitySelected = !userLanguages.isEmpty();


        return UserProjectManagementSubRes.builder()
                .id(u.getId())
                .username(u.getUsername())
                .email(u.getEmail())
                .avatar(u.getAvatar())
                .kakao(u.getKakao())
                .role(u.getRole().getName())
                .gender(u.getGender())
                .status(u.getStatus())
                .joinDt(u.getJoinDt())
                .department(u.getDepartment().getName())
                .active(u.getActive())

                .nationality(isNationalitySelected ? userLanguages.get(0).getLanguage().getId() : "")
                .flag(isNationalitySelected ? userLanguages.get(0).getLanguage().getFlag() : "")

                .assignedRoles(projectRepository.getUserProjectRolesByUserIdAndProjectId(projectId, u.getId()))

                .build();
    }

    @Mapping(target = "role", source = "role.name")
    @Mapping(target = "type", source = "loginType")
    public abstract UserReturnJwt userToUserReturnJWT(User user);

    @Mapping(target = "role", source = "role.name")
    @Mapping(target = "type", source = "loginType")
    public abstract UserRegisterRes userToUserRegisterResponse(User save);
}