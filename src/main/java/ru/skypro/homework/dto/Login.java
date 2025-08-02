package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.*;

@Data
@Schema(description = "Данные для входа")
public class Login {
    @Schema(description = "Логин", example = "user@example.com")
    @NotBlank
    @Size(min = 4, max = 32)
    private String username;

    @Schema(description = "Пароль", example = "password123")
    @NotBlank
    @Size(min = 8, max = 16)
    private String password;
}