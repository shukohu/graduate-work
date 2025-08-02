package ru.skypro.homework.service;

import ru.skypro.homework.dto.NewPasswordDto;
import ru.skypro.homework.dto.UserDto;

public interface UserService {
    void updatePassword(NewPasswordDto newPassword);
    UserDto getCurrentUser();
}