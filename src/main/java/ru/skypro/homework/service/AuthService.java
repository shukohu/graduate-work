package ru.skypro.homework.service;

import ru.skypro.homework.dto.Login;
import ru.skypro.homework.dto.Register;

/**
 * Интерфейс сервиса аутентификации
 * Определяет контракт для операций входа и регистрации
 *
 * @author SkyPro Team
 * @version 1.0
 */


public interface AuthService {

    /**
     * Регистрация нового пользователя
     *
     * @param register DTO с данными регистрации
     */


    void register(Register register);

    /**
     * Аутентификация пользователя
     *
     * @param login DTO с данными для входа
     */


    void login(Login login);
}
