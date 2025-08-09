package ru.skypro.homework.service;

import ru.skypro.homework.dto.*;

import javax.validation.Valid;

public interface UserService {
    void updatePassword(NewPasswordDto newPassword);
    UserDto getCurrentUser();

    String login(@Valid Login login);

    UserDto register(@Valid Register register);

    UserDto updateUser(@Valid UpdateUserDto updateUserDto);

    UserDto getUser();
}