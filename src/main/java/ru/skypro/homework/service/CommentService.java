package ru.skypro.homework.service;
import ru.skypro.homework.dto.*;
import java.util.List;
public interface CommentService {
    List<CommentDto> getCommentsByAdId(Integer adId);

    CommentDto getCommentById(Integer AdId, Integer commentId);

    CommentDto createComment(Integer adId, CreateOrUpdateCommentDto dto);

    CommentDto updateComment(Integer adId, Integer commentId, CreateOrUpdateCommentDto dto);

    void deleteComment(Integer adId, Integer commentId);
}
