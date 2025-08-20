package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.service.ImageService;
import ru.skypro.homework.service.UserService;


@Tag(name = "Пользователи")
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final ImageService imageService;


    @Operation(summary = "Получить данные текущего пользователя")
    @GetMapping("/me")
    public UserDto getUser(Authentication authentication) {
        return userService.getCurrentUser(authentication.getName());
    }

    @Operation(summary = "Обновить данные текущего пользователя")
    @PatchMapping("/me")
    UpdateUserDto updateUser(@RequestBody UpdateUserDto dto, Authentication authentication) {
        UserDto updated = userService.updateUser(authentication.getName(), dto);
        UpdateUserDto out = new UpdateUserDto();
        out.setFirstName(updated.getFirstName());
        out.setLastName(updated.getLastName());
        out.setPhone(updated.getPhone());
        return out;
    }


    @Operation(summary = "Сменить пароль текущего пользователя")
    @PostMapping("/set_password")
    public void setPassword(@RequestBody NewPasswordDto dto, Authentication authentication) {
        userService.changePassword(authentication.getName(), dto);
    }

    @Operation(summary = "Обновление аватара пользователя")
    @PatchMapping(value = "/me/image", consumes = "multipart/form-data")
    public void updateUserImage(@RequestParam("image")MultipartFile image, Authentication authentication)throws Exception {
        userService.updateUserImage(authentication.getName(), image.getBytes(), image.getOriginalFilename());
    }
}

