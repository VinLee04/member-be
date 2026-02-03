package com.demo.app.service;

import com.demo.app.dto.response.position.PositionRes;
import com.demo.app.repository.PositionRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class PositionService {

    PositionRepository positionRepository;

    public List<PositionRes> getAll() {
        return positionRepository.getAllForManagement();
    }

    public List<String> createList(List<String> names) {
        names.forEach(positionRepository::createByName);
        return names;
    }

    public void deleteList(List<Integer> positionIds) {
        positionRepository.deleteAllById(positionIds);
    }
}
