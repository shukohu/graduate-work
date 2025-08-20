package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Полная информация об объявлении")
public class ExtendedAdDto {
    @Schema(description = "ID объявления")
    private Integer pk;

    @Schema(description = "Имя автора")
    private String authorFirstName;

    @Schema(description = "Фамилия автора")
    private String authorLastName;

    @Schema(description = "Описание объявления")
    private String description;

    @Schema(description = "Email автора")
    private String email;

    @Schema(description = "Ссылка на изображение")
    private String image;

    @Schema(description = "Телефон автора")
    private String phone;

    @Schema(description = "Цена")
    private Integer price;

    @Schema(description = "Заголовок")
    private String title;
}
