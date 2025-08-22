package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.exception.NotFoundException;
import ru.skypro.homework.mapper.UserMapper;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.ImageService;
import ru.skypro.homework.service.UserService;

import java.io.IOException;
import java.util.UUID;
/**
 * Сервис для управления пользователями
 * Обеспечивает операции с профилями пользователей
 *
 * @author SkyPro Team
 * @version 1.0
 */



@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final UserMapper userMapper;
    private final ImageService imageService;


    /**
     * Получение пользователя по идентификатору
     *
     * @param id уникальный идентификатор пользователя
     * @return сущность пользователя
     * @throws NotFoundException если пользователь с указанным ID не найден
     */


    @Override
    public void updatePassword(String name, NewPasswordDto newPassword) {

    }

    @Override
    public UserDto getCurrentUser(String username) {
        return userMapper.toDto(find(username));
    }

    @Override
    public String login(Login login) {
        return "";
    }


    @Override
    public UserDto updateUser(String username, UpdateUserDto dto) {
        UserEntity u = find(username);
        u.setFirstName(dto.getFirstName());
        u.setLastName(dto.getLastName());
        u.setPhone(dto.getPhone());
        return userMapper.toDto(userRepository.save(u));
    }

    @Override
    public void changePassword(String username, NewPasswordDto dto) {

    }

    @Override
    public String updateUserImage(String username, byte[] content, String originalFilename) {
        try {
            String ext = originalFilename != null && originalFilename.contains(".") ? originalFilename.substring(originalFilename.lastIndexOf('.') + 1) : "jpg";
            String fileName = UUID.randomUUID() + "." + ext;
            imageService.saveImage(new org.springframework.mock.web.MockMultipartFile("image", fileName, null, content));
            UserEntity u = find(username);
            u.setImage(fileName);
            userRepository.save(u);
            return fileName;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public UserEntity getUserById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    }

    /**
     * Получение информации о текущем пользователе
     *
     * @param username имя пользователя (email)
     * @return DTO с информацией о пользователе
     * @throws NotFoundException если пользователь не найден
     */


    private UserEntity find(String username) {
        return userRepository.findByEmail(username).orElseThrow(() -> new NotFoundException("user not found"));
    }
}
