package ru.skypro.homework.service;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.model.CommentEntity;

public interface CommentService {
    CommentsDto getComments(Integer adId);

    CommentDto addComment(Integer adId, String Username, CreateOrUpdateCommentDto dto);

    CommentDto updateComment(Integer adId, Integer commentId, String username, CreateOrUpdateCommentDto dto);

    void deleteComment(Integer adId, Integer commentId, String username);

    CommentEntity getCommentById(int i);
}
