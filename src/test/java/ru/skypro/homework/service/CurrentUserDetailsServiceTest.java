package ru.skypro.homework.service;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.UserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

public class CurrentUserDetailsServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CurrentUserDetailsService currentUserDetailsService;

    public CurrentUserDetailsServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testLoadUserByUsername() {
        UserEntity user = new UserEntity();
        user.setUsername("admin");
        user.setPassword("encodedPassword");

        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(user));
        UserDetails result = currentUserDetailsService.loadUserBtUsername("admin");

        assertNotNull(result);
        assertEquals("admin", result.getUsername());
    }
}
