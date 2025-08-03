package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.List;

@Data
@Schema(description = "Список комментариев с количеством")
public class CommentsDto {
    @Schema(description = "Общее количество комментариев")
    private Integer count;

    @Schema(description = "Список комментариев")
    private List<CommentDto> results;
}
