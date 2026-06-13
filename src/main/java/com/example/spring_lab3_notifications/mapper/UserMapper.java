package com.example.spring_lab3_notifications.mapper;

import org.springframework.stereotype.Component;

import com.example.spring_lab3_notifications.model.dto.UserDto;
import com.example.spring_lab3_notifications.model.entity.User;

@Component
public class UserMapper {

    public UserDto mapToDto(User user) {
        UserDto dto = new UserDto();

        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setDeviceToken(user.getDeviceToken());
        dto.setTelegramChatId(user.getTelegramChatId());
        dto.setCreatedAt(user.getCreatedAt());

        return dto;
    }
}