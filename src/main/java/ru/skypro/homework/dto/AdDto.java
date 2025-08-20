package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Data
@Schema(description = "Информация об объявлении")
@Getter
@Setter
@NoArgsConstructor
public class AdDto {
    @Schema(description = "ID автора", example = "1")
    private Integer author;

    @Schema(description = "Ссылка на изображение", example = "/images/1.jpg")
    private String image;

    @Schema(description = "ID объявления", example = "1")
    private Integer pk;

    @Schema(description = "Цена", example = "10000")
    private Integer price;

    @Schema(description = "Заголовок", example = "Продам ноутбук")
    private String title;
    private String description;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
