package com.example.spring_lab3_notifications.service;


import com.example.spring_lab3_notifications.model.dto.UserDto;

import com.example.spring_lab3_notifications.model.entity.User;

import com.example.spring_lab3_notifications.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldCreateUser() {

        UserDto dto = UserDto.builder()
                .name("Иван Иванов")
                .email("ivan@example.com")
                .phone("+79990001122")
                .deviceToken("device-token-123")
                .telegramChatId("123456789")
                .build();

        
        //типо вернулся из repository.save().
        User savedUser = new User();

        savedUser.setName(dto.getName());
        savedUser.setEmail(dto.getEmail());
        savedUser.setPhone(dto.getPhone());
        savedUser.setDeviceToken(dto.getDeviceToken());
        savedUser.setTelegramChatId(dto.getTelegramChatId());

        //поведение mock-репозитория
        when(userRepository.save(any(User.class)))
                .thenReturn(savedUser);

        User result = userService.createUser(dto);

        assertNotNull(result);

        assertEquals("Иван Иванов", result.getName());

        assertEquals("ivan@example.com", result.getEmail());
    }
}