package ru.skypro.homework.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.skypro.homework.dto.NewPasswordDto;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.impl.UserServiceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void updatePassword_ShouldUpdateWhenCurrentPasswordValid() {
        NewPasswordDto dto = new NewPasswordDto("\"skyPro125\"","\"SkyPro678\"");
        dto.setCurrentPassword("oldPass");
        dto.setNewPassword("newPass");

        UserEntity user = new UserEntity();
        user.setPassword("encodedOldPass");

        when(userRepository.findByEmail(any())).thenReturn(java.util.Optional.of(user));
        when(passwordEncoder.matches("oldPass", "encodedOldPass")).thenReturn(true);
        when(passwordEncoder.encode("newPass")).thenReturn("encodedNewPass");

        userService.updatePassword(dto);

        assertEquals("encodedNewPass", user.getPassword());
        verify(userRepository).save(user);
    }
}