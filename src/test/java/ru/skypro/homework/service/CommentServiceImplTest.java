package ru.skypro.homework.service;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.skypro.homework.model.CommentEntity;
import ru.skypro.homework.repository.CommentRepository;
import ru.skypro.homework.service.impl.CommentServiceImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

public class CommentServiceImplTest {

    @Mock
    private CommentRepository commentRepository;
    @InjectMocks
    private CommentServiceImpl commentService;

    public CommentServiceImplTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindCommentById() {
        CommentEntity comment = new CommentEntity();
        comment.setId(1);
        comment.setText("Ad");

        when(commentRepository.findById(1)).thenReturn(Optional.of(comment));

        CommentEntity result = commentService.getCommentById(1);

        assertNotNull(result);
        assertEquals("Ad", result.getText());
    }
}
