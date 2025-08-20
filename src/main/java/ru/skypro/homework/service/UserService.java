package ru.skypro.homework.service;

import ru.skypro.homework.dto.*;
import ru.skypro.homework.model.UserEntity;

public interface UserService {
    void updatePassword(String name, NewPasswordDto newPassword);
    UserDto getCurrentUser(String username);

    String login(Login login);

    UserDto register(Register register);

    UserDto updateUser(String name, UpdateUserDto updateUserDto);

    UserDto getUser(String name);

    void changePassword(String username, NewPasswordDto dto);

    String updateUserImage(String username, byte[] content, String originalFileName);

    UserEntity getUserById(int i);
}