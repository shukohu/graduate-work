package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.*;

@Data
@Schema(description = "Создание или обновление объявления")
public class CreateOrUpdateAdDto {
    @Schema(description = "Заголовок", minLength = 4, maxLength = 32)
    @NotBlank
    @Size(min = 4, max = 32)
    private String title;

    @Schema(description = "Цена", minimum = "0", maximum = "10000000")
    @Min(0)
    @Max(10000000)
    private Integer price;

    @Schema(description = "Описание", minLength = 8, maxLength = 64)
    @Size(min = 8, max = 64)
    private String description;

    public CreateOrUpdateAdDto(String t, int i, String d) {

    }
}
