package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.skypro.homework.dto.CommentDto;
import ru.skypro.homework.dto.CommentsDto;
import ru.skypro.homework.dto.CreateOrUpdateCommentDto;
import ru.skypro.homework.service.CommentService;

@Tag(name = "Комментарии")
@RestController
@RequestMapping("/ads")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @Operation(summary = "Получить комментарии объявления")
    @GetMapping("/{adId}/comments")
    public CommentsDto getComments(@PathVariable Integer adId) {
        return commentService.getComments(adId);
    }

    @Operation(summary = "Добавить комментарий")
    @PostMapping("/{adId}/comments")
    public CommentDto addComment(
            @PathVariable Integer adId,
            @RequestBody CreateOrUpdateCommentDto comment) {
        return commentService.addComment(adId, comment);
    }
}