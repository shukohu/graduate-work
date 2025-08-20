package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.skypro.homework.dto.CommentDto;
import ru.skypro.homework.dto.CommentsDto;
import ru.skypro.homework.dto.CreateOrUpdateCommentDto;
import ru.skypro.homework.service.CommentService;


@Tag(name = "Комментарии")
@RestController
@RequestMapping("/ads/{adId}/comments")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @Operation(summary = "Получить комментарии к объявлению")
    @GetMapping
    public CommentsDto getComments(@PathVariable Integer adId) {
        return commentService.getComments(adId);
    }

    @Operation(summary = "Создать комментарий")
    @PostMapping
    public CommentDto addComment (@PathVariable Integer adId,@RequestBody CreateOrUpdateCommentDto dto, Authentication authentication) {
        return commentService.addComment(adId, authentication.getName(), dto);
    }

    @Operation(summary = "Обновить комментарий")
    @PutMapping("/{commentId}")
    public CommentDto updateComment(@PathVariable Integer adId, @PathVariable Integer commentId, @RequestBody CreateOrUpdateCommentDto dto, Authentication authentication) {
        return commentService.updateComment(adId, commentId, authentication.getName(), dto);
    }

    @Operation(summary = "Удалить комментарий")
    @DeleteMapping("/{commentId}")
    public void deleteComment(@PathVariable Integer adId, @PathVariable Integer commentId, Authentication authentication) {
        commentService.deleteComment(adId, commentId,authentication.getName());
    }
}
