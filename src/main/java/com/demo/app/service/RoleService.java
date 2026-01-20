package com.demo.app.service;

import com.demo.app.entity.Role;
import com.demo.app.exception.AppException;
import com.demo.app.exception.ErrorCode;
import com.demo.app.repository.RoleRepository;
import com.demo.app.type.RoleType;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class RoleService {
    RoleRepository roleRepository;

    public Role getByName(RoleType roleName) {
        return roleRepository.findByName(roleName.name()).orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
    }
}
