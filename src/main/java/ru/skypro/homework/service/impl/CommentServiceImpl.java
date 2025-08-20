package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.exception.NotFoundException;
import ru.skypro.homework.mapper.CommentMapper;
import ru.skypro.homework.model.AdEntity;
import org.springframework.security.access.AccessDeniedException;
import ru.skypro.homework.model.CommentEntity;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.CommentRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.CommentService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    @Override
    public CommentsDto getComments(Integer adId) {
        AdEntity ad = adRepository.findById(adId).orElseThrow(() -> new NotFoundException("ad not found"));
        List<CommentDto> list = commentRepository.findByAd(ad).stream().map(commentMapper::toDto).toList();
        CommentsDto dto = new CommentsDto();
        dto.setCount(list.size());
        dto.setResults(list);
        return dto;
    }

    @Override
    public CommentDto addComment(Integer adId, String username, CreateOrUpdateCommentDto dto) {
        AdEntity ad = adRepository.findById(adId).orElseThrow(() -> new NotFoundException("ad not found"));
        UserEntity author = userRepository.findByEmail(username).orElseThrow(() -> new NotFoundException("user not found"));
        CommentEntity c = commentMapper.toEntity(dto);
        c.setAd(ad);
        c.setAuthor(author);
        c.setCreatedAt(LocalDateTime.now());
        return commentMapper.toDto(commentRepository.save(c));
    }

    @Override
    public CommentDto updateComment(Integer adId, Integer commentId, String username, CreateOrUpdateCommentDto dto) {
        CommentEntity c = commentRepository.findById(commentId).orElseThrow(() -> new NotFoundException("comment not found"));
        if (!isOwnerOrAdmin(c.getAuthor().getEmail(), username)) {
            throw new AccessDeniedException("forbidden");
        }
        c.setText(dto.getText());
        return commentMapper.toDto(commentRepository.save(c));
    }

    @Override
    public void deleteComment(Integer adId, Integer commentId, String username) {
        CommentEntity c = commentRepository.findById(commentId).orElseThrow(() -> new NotFoundException("comment not found"));
        if (!isOwnerOrAdmin(c.getAuthor().getEmail(), username)){
            throw new AccessDeniedException("forbidden");
        }
        commentRepository.delete(c);
    }

    @Override
    public CommentEntity getCommentById(int i) {
        return null;
    }

    private boolean isOwnerOrAdmin(String ownerEmail, String username) {
        if (ownerEmail.equals(username)) return true;
        return userRepository.findByEmail(username).map(user -> user.getRole().name().equals("Admin")).orElse(false);
    }
}
