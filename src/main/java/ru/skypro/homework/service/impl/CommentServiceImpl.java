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

/**
 * Сервис для работы с комментариями к объявлениям
 * Обеспечивает создание, получение, обновление и удаление комментариев
 *
 * @author SkyPro Team
 * @version 1.0
 */


@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;


    /**
     * Получение всех комментариев для объявления
     *
     * @param adId идентификатор объявления
     * @return DTO с списком комментариев и их количеством
     * @throws NotFoundException если объявление не найдено
     */


    @Override
    public CommentsDto getComments(Integer adId) {
        AdEntity ad = adRepository.findById(adId).orElseThrow(() -> new NotFoundException("ad not found"));
        List<CommentDto> list = commentRepository.findByAd(ad).stream().map(commentMapper::toDto).toList();
        CommentsDto dto = new CommentsDto();
        dto.setCount(list.size());
        dto.setResults(list);
        return dto;
    }



    /**
     * Добавление комментария к объявлению
     *
     * @param adId идентификатор объявления
     * @param username имя пользователя
     * @param dto DTO с данными комментария
     * @return созданный комментарий в формате DTO
     * @throws NotFoundException если объявление или пользователь не найдены
     */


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

    /**
     * Обновление комментария
     *
     * @param adId идентификатор объявления
     * @param commentId идентификатор комментария
     * @param username имя пользователя
     * @param dto DTO с обновленными данными комментария
     * @return обновленный комментарий в формате DTO
     * @throws NotFoundException если комментарий не найден
     * @throws AccessDeniedException если недостаточно прав для обновления
     */


    @Override
    public CommentDto updateComment(Integer adId, Integer commentId, String username, CreateOrUpdateCommentDto dto) {
        CommentEntity c = commentRepository.findById(commentId).orElseThrow(() -> new NotFoundException("comment not found"));
        if (!isOwnerOrAdmin(c.getAuthor().getEmail(), username)) {
            throw new AccessDeniedException("forbidden");
        }
        c.setText(dto.getText());
        return commentMapper.toDto(commentRepository.save(c));
    }

    /**
     * Удаление комментария
     *
     * @param adId идентификатор объявления
     * @param commentId идентификатор комментария
     * @param username имя пользователя
     * @throws NotFoundException если комментарий не найден
     * @throws AccessDeniedException если недостаточно прав для удаления
     */


    @Override
    public void deleteComment(Integer adId, Integer commentId, String username) {
        CommentEntity c = commentRepository.findById(commentId).orElseThrow(() -> new NotFoundException("comment not found"));
        if (!isOwnerOrAdmin(c.getAuthor().getEmail(), username)){
            throw new AccessDeniedException("forbidden");
        }
        commentRepository.delete(c);
    }
    /**
     * Получение комментария по идентификатору
     *
     * @param id идентификатор комментария
     * @return сущность комментария
     * @throws NotFoundException если комментарий не найден
     */

    @Override
    public CommentEntity getCommentById(int i) {
        return commentRepository.findById(i).orElseThrow(() -> new NotFoundException("Comment nor found with id:" + i));
    }


    /**
     * Проверка прав пользователя на операцию с комментарием
     *
     * @param ownerEmail email владельца комментария
     * @param username имя пользователя
     * @return true если пользователь является владельцем или администратором
     */



    private boolean isOwnerOrAdmin(String ownerEmail, String username) {
        if (ownerEmail.equals(username)) return true;
        return userRepository.findByEmail(username).map(user -> user.getRole().name().equals("Admin")).orElse(false);
    }
}
