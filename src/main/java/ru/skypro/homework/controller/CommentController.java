package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.skypro.homework.dto.CommentDto;
import ru.skypro.homework.dto.CreateOrUpdateCommentDto;
import ru.skypro.homework.service.CommentService;

import javax.validation.Valid;
import java.util.List;

@Tag(name = "Комментарии")
@RestController
@RequestMapping("/ads")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @GetMapping
    public ResponseEntity<List<CommentDto>> getComments(@PathVariable Integer adId) {
        return ResponseEntity.ok(commentService.getCommentsByAdId(adId));
    }

    @GetMapping("/{commentId}")
    public ResponseEntity<CommentDto> getCommentById(@PathVariable Integer adId, @PathVariable Integer commentId) {
        return ResponseEntity.ok(commentService.getCommentById(adId, commentId));
    }

    @PostMapping
    public ResponseEntity<CommentDto> createComment(@PathVariable Integer adId, @Valid @RequestBody CreateOrUpdateCommentDto dto) {
        return ResponseEntity.ok(commentService.createComment(adId, dto));
    }

    @PatchMapping("/{commentId}")
    public ResponseEntity<CommentDto> updateComment(@PathVariable Integer adId, @PathVariable Integer commentId, @Valid @RequestBody CreateOrUpdateCommentDto dto) {
        return ResponseEntity.ok(commentService.updateComment(adId, commentId, dto));
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable Integer adId, @PathVariable Integer commentId) {
        commentService.deleteComment(adId, commentId);
        return ResponseEntity.ok().build();
    }
}
