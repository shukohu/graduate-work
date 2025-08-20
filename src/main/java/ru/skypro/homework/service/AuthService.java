package ru.skypro.homework.service;

import ru.skypro.homework.dto.Login;
import ru.skypro.homework.dto.Register;

public interface AuthService {
    void register(Register register);

    void login(Login login);
}
