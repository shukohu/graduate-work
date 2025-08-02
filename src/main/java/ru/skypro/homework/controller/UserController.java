package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.skypro.homework.dto.NewPasswordDto;
import ru.skypro.homework.dto.UserDto;
import ru.skypro.homework.service.UserService;

@Tag(name = "Пользователи")
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @Operation(summary = "Обновить пароль")
    @PostMapping("/set_password")
    public void setPassword(@RequestBody NewPasswordDto newPassword) {
        userService.updatePassword(newPassword);
    }

    @Operation(summary = "Получить информацию о пользователе")
    @GetMapping("/me")
    public UserDto getUser() {
        return userService.getCurrentUser();
    }
}
