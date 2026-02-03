package com.demo.app.mapper;


import com.demo.app.dto.request.programming_tool.ProgrammingToolCreationReq;
import com.demo.app.dto.request.programming_tool.ProgrammingToolUpdateReq;
import com.demo.app.dto.response.programming_tool.ProgrammingToolRes;
import com.demo.app.entity.ProgrammingTool;
import com.demo.app.entity.User;
import com.demo.app.type.RoleType;
import org.mapstruct.Condition;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProgrammingToolMapper {

    @Mapping(target = "accepted", source = "isAccepted")
    @Mapping(target = "requesterId", source = "requester.id")
    @Mapping(target = "requesterName", source = "requester.username")
    @Mapping(target = "requesterAvatar", source = "requester.avatar")
    ProgrammingToolRes entityToEntityRes(ProgrammingTool programmingTool);

    // when create if user has ADMIN or LEADER role then isAccepted = true, else false
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "requester", source = "user")
    @Mapping(target = "isAccepted", expression = "java(getIsAccepted(user.getRole().getName()))")
    ProgrammingTool entityCreationReqToEntity(ProgrammingToolCreationReq creationReq, User user);

    @Condition
    default boolean getIsAccepted(RoleType userRole) {
        return userRole.equals(RoleType.ADMIN) || userRole.equals(RoleType.LEADER);
    }
}
