package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Данные для обновления информации о пользователе")
public class UpdateUserDto {

    @Size(min = 3, max = 10)
    @Schema(description = "Имя пользователя", example = "Иван")
    private String firstName;

    @Size(min = 3, max = 10)
    @Schema(description = "Фамилия пользователя", example = "Иванов")
    private String lastName;

    @Pattern(regexp = "\\+7\\s?\\(?\\d{3}\\)?\\s?\\d{3}-?\\d{2}-?\\d{2}")
    @Schema(description = "Телефон пользователя", example = "+7 (999) 123-45-67")
    private String phone;
}