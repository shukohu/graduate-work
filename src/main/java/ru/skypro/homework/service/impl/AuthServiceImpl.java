package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.Login;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AuthService;

import java.util.Optional;

/**
 * Сервис аутентификации и регистрации пользователей
 * Обеспечивает процессы входа и регистрации в системе
 *
 * @author SkyPro Team
 * @version 1.0
 */

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Регистрация нового пользователя в системе
     *
     * @param register DTO объект с данными для регистрации
     * @throws IllegalArgumentException если пользователь с таким email уже существует
     */

    @Override
    public void register(Register register) {
        if (userRepository.findByEmail(register.getEmail()).isPresent()) {
            throw new IllegalArgumentException("User already exist");
        }
        UserEntity user = UserEntity.builder()
                .email(register.getEmail())
                .password(passwordEncoder.encode(register.getPassword()))
                .firstName(register.getFirstName())
                .lastName(register.getLastName())
                .phone(register.getPhone())
                .role(register.getRole())
                .build();
        userRepository.save(user);
    }
    /**
     * Аутентификация пользователя в системе
     *
     * @param login DTO объект с данными для входа
     */

    @Override
    public void login(Login login) {

    }
}