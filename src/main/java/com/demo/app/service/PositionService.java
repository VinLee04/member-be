package com.demo.app.service;

import com.demo.app.dto.request.position.PositionReq;
import com.demo.app.dto.response.position.PositionRes;
import com.demo.app.entity.Position;
import com.demo.app.mapper.PositionMapper;
import com.demo.app.repository.PositionRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class PositionService {

    PositionRepository positionRepository;
    PositionMapper positionMapper;

    public List<PositionRes> getAll() {
        return positionRepository.findAll().stream().map(positionMapper::positionToPositionRes).toList();
    }

    public List<String> createList(PositionReq positionRequests) {
        Set<String> positionNames = new HashSet<>(positionRequests.getPositionNames());
        List<Position> positions = positionNames.stream().map(Position::new).toList();

        positionRepository.saveAll(positions);
        return positions.stream().map(Position::getId).toList();
    }

    public List<String> deleteList(PositionReq positionRequests) {
        Set<String> positionNames = new HashSet<>(positionRequests.getPositionNames());
        List<Position> positions = positionNames.stream().map(Position::new).toList();

        positionRepository.deleteAll(positions);
        return positions.stream().map(Position::getId).toList();
    }
}
