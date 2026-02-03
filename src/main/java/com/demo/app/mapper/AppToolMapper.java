package com.demo.app.mapper;


import com.demo.app.dto.request.app_tool.AppToolCreationReq;
import com.demo.app.dto.response.app_tool.AppToolResponse;
import com.demo.app.entity.AppTool;
import com.demo.app.entity.User;
import com.demo.app.type.RoleType;
import org.mapstruct.Condition;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AppToolMapper {

    @Mapping(target = "status", expression ="java(appTool.getIsAccepted()?\"ACCEPTED\":\"REQUESTING\")")
    @Mapping(target = "requesterId", source = "requester.id")
    @Mapping(target = "requesterName", source = "requester.username")
    @Mapping(target = "requesterAvatar", source = "requester.avatar")
    AppToolResponse entityToEntityRes(AppTool appTool);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "requester", source = "user")
    @Mapping(target = "logo", ignore = true)
    @Mapping(target = "isAccepted", expression = "java(getIsAccepted(user.getRole().getName()))")
    AppTool entityCreationReqToEntity(AppToolCreationReq creationReq, User user);

    @Condition
    default boolean getIsAccepted(RoleType userRole) {
        return userRole.equals(RoleType.ADMIN) || userRole.equals(RoleType.LEADER);
    }
//    ProgrammingTool entityCreationRequestToEntity(ProgrammingToolCreationRequest languageCreationRequest);

}
