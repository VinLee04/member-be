package com.demo.app.mapper;


import com.demo.app.dto.request.programming_tool.ProgrammingToolCreationReq;
import com.demo.app.dto.request.programming_tool.ProgrammingToolUpdateReq;
import com.demo.app.dto.response.programming_tool.ProgrammingToolRes;
import com.demo.app.entity.ProgrammingTool;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProgrammingToolMapper {

    ProgrammingToolRes entityToEntityRes(ProgrammingTool programmingTool);

    ProgrammingTool entityUpdateReqToEntity(ProgrammingToolUpdateReq programmingToolUpdateReq);
    ProgrammingTool entityCreationReqToEntity(ProgrammingToolCreationReq programmingToolCreationReq);

}
