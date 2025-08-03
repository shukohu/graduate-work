package ru.skypro.homework.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.service.UserService;

import javax.validation.Valid;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserDto> getUser() {
        return ResponseEntity.ok(userService.getUser());
    }

    @PatchMapping("/me")
    public ResponseEntity<UserDto> updateUser(@Valid @RequestBody UpdateUserDto updateUserDto) {
        return ResponseEntity.ok(userService.updateUser(updateUserDto));
    }

    @PostMapping("/setPassword")
    public ResponseEntity<Void> setPassword(@Valid @RequestBody NewPasswordDto newPasswordDto) {
        userService.updatePassword(newPasswordDto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@Valid @RequestBody Register register) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.register(register));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody Login login) {
        return ResponseEntity.ok(userService.login(login));
    }
}

