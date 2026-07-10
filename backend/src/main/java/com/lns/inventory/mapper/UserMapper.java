package com.lns.inventory.mapper;

import com.lns.inventory.dto.request.RegisterRequestDTO;
import com.lns.inventory.entity.User;

public class UserMapper {

    private UserMapper() {
    }

    public static User toEntity(RegisterRequestDTO dto) {

        User user = new User();

        user.setUsername(dto.getUsername());

        return user;
    }
}