package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import javax.validation.constraints.*;

@Data
@Schema(description = "Обновление пароля")
@AllArgsConstructor
@Builder
public class NewPasswordDto {

    @Size(min = 8, max = 16)
    @Schema(description = "Текущий пароль", example = "skyPro125")
    private String currentPassword;

    @Size(min = 8, max = 16)
    @Schema(description = "Новый пароль", example = "SkyPro678")
    private String newPassword;

}


