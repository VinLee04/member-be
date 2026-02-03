package com.demo.app.mapper;


import com.demo.app.dto.request.position.PositionCreationReq;
import com.demo.app.dto.response.position.PositionRes;
import com.demo.app.entity.Position;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PositionMapper {

    PositionRes positionToPositionRes(Position position);


}
