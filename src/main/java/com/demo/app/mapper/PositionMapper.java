package com.demo.app.mapper;


import com.demo.app.dto.response.position.PositionRes;
import com.demo.app.entity.Position;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PositionMapper {

    @Mapping(target = "position", source = "id")
    PositionRes positionToPositionRes(Position position);

//    public List<Position> positionCreationRequestToPosition(PositionRequest positionRequest) {
//        return positionRequest.getPositionNames().stream().map(Position::new).toList();
//    }

}
