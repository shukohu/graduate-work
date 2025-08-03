package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.model.CommentEntity;
import ru.skypro.homework.repository.CommentRepository;
import ru.skypro.homework.service.CommentService;

import java.time.Instant;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;

    @Override
    public List<CommentDto> getCommentsByAdId(Integer adId) {
        List<CommentEntity> comments = commentRepository.findByAdId(adId);
        return comments.stream().map(this::toDto).collect(Collectors.toList());
    }
    @Override
    public CommentDto getCommentById(Integer adId, Integer commentId) {
        CommentEntity comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new NoSuchElementException("Comment not found"));
        if (!comment.getAdId().equals(adId)) {
            throw new IllegalArgumentException("Comment does not belong to the specified ad");
        }
        return toDto(comment);
    }
    @Override
    public CommentDto createComment(Integer adId, CreateOrUpdateCommentDto dto) {
        CommentEntity comment = CommentEntity.builder()
                .adId(adId)
                .author(CURRENT_USER_ID)
                .authorFirstName("User"+CURRENT_USER_ID) // можно из UserService вытягивать, упрощаем
                .authorImage(null)
                .createdAt(Instant.now().toEpochMilli())
                .text(dto.getText())
                .build();
        commentRepository.save(comment);
        return toDto(comment);
    }
    @Override
    public CommentDto updateComment(Integer adId, Integer commentId, CreateOrUpdateCommentDto dto) {
        CommentEntity comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new NoSuchElementException("Comment not found"));
        if (!comment.getAdId().equals(adId)) {
            throw new IllegalArgumentException("Comment does not belong to the specified ad");
        }
        comment.setText(dto.getText());
        commentRepository.save(comment);
        return toDto(comment);
    }
    @Override
    public void deleteComment(Integer adId, Integer commentId) {
        CommentEntity comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new NoSuchElementException("Comment not found"));
        if (!comment.getAdId().equals(adId)) {
            throw new IllegalArgumentException("Comment does not belong to the specified ad");
        }
        commentRepository.delete(comment);
    }

    private CommentDto toDto(CommentEntity comment) {
        return CommentDto.builder()
                .pk(comment.getPk())
                .author(comment.getAuthor())
                .authorFirstName(comment.getAuthorFirstName())
                .authorImage(comment.getAuthorImage())
                .createdAt(comment.getCreatedAt())
                .text(comment.getText())
                .build();
    }
}
