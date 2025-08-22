package ru.skypro.homework.service;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.security.crypto.password.PasswordEncoder;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.impl.AuthServiceImpl;


import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceImplTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private AuthServiceImpl authService;

    private AuthServiceImplTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterUser() {
        Register register = new Register();
        register.setUsername("new user");
        register.setPassword("123");
        register.setFirstName("John");
        register.setLastName("Doe");
        register.setPhone("+79999999999");
        register.setRole(Role.USER);

        when(passwordEncoder.encode("123")).thenReturn("encoded123");
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.empty());

        UserEntity savedUser = new UserEntity();
        savedUser.setId(1);
        savedUser.setEmail("test@example.com");
        when(userRepository.save(any(UserEntity.class))).thenReturn(savedUser);

        assertDoesNotThrow(() -> authService.register(register));
        verify(passwordEncoder, times(1)).encode("123");
        verify(userRepository, times(1)).findByEmail("test@example.com");
        verify(userRepository, times(1)).save(any(UserEntity.class));
    }
}