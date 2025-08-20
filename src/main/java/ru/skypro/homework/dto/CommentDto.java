package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Data
@Schema(description = "Комментарий к объявлению")
public class CommentDto {
    @Schema(description = "ID автора")
    private Integer author;

    @Schema(description = "Ссылка на аватар автора")
    private String authorImage;

    @Schema(description = "Имя автора")
    private String authorFirstName;

    @Schema(description = "Дата создания (timestamp)")
    private Long createdAt;

    @Schema(description = "ID комментария")
    private Integer pk;

    @Schema(description = "Текст комментария")
    private String text;

    public static Object builder() {
        return null;
    }
}
