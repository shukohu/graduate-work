package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.*;

@Data
@Schema(description = "Регистрация пользователя")
public class Register {
    @Schema(description = "Логин", minLength = 4, maxLength = 32)
    @NotBlank
    @Size(min = 4, max = 32)
    private String username;

    @Schema(description = "Пароль", minLength = 8, maxLength = 16)
    @NotBlank
    @Size(min = 8, max = 16)
    private String password;

    @Schema(description = "Имя", minLength = 2, maxLength = 16)
    @NotBlank
    @Size(min = 2, max = 16)
    private String firstName;

    @Schema(description = "Фамилия", minLength = 2, maxLength = 16)
    @NotBlank
    @Size(min = 2, max = 16)
    private String lastName;

    @Schema(description = "Телефон")
    @Pattern(regexp = "\\+7\\s?\\(?\\d{3}\\)?\\s?\\d{3}-?\\d{2}-?\\d{2}")
    private String phone;

    @Schema(description = "Роль", allowableValues = {"USER", "ADMIN"})
    private Role role = Role.USER;
}