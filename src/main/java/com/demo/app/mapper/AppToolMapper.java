package com.demo.app.mapper;


import com.demo.app.dto.request.app_tool.AppToolCreationReq;
import com.demo.app.dto.response.app_tool.AppToolResponse;
import com.demo.app.entity.AppTool;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AppToolMapper {

    AppToolResponse entityToEntityRes(AppTool appTool);

    AppTool entityCreationReqToEntity(AppToolCreationReq creationReq);

//    ProgrammingTool entityCreationRequestToEntity(ProgrammingToolCreationRequest languageCreationRequest);

}
