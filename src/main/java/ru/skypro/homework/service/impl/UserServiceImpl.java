package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void updatePassword(NewPasswordDto newPassword) {
        UserEntity user = getCurrentUserEntity();
        if (!passwordEncoder.matches(newPassword.getCurrentPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid current password");
        }
        user.setPassword(passwordEncoder.encode(newPassword.getNewPassword()));
        userRepository.save(user);
    }

    @Override
    public UserDto getCurrentUser() {
        UserEntity entity = getCurrentUserEntity();
        return mapToDto(entity);
    }

    @Override
    public String login(Login login) {
        return "";
    }

    @Override
    public UserDto register(Register register) {
        return new UserDto();
    }

    @Override
    public UserDto updateUser(UpdateUserDto updateUserDto) {
        return new UserDto();
    }

    @Override
    public UserDto getUser() {
        return new UserDto();
    }


    private UserEntity getCurrentUserEntity() {
        return userRepository.findByEmail("current@user.com")
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    private UserDto mapToDto(UserEntity entity) {
        UserDto dto = new UserDto();
        dto.setId(entity.getId());
        dto.setEmail(entity.getEmail());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setPhone(entity.getPhone());
        dto.setRole(Role.valueOf(entity.getRole()));
        dto.setImage(entity.getImagePath());
        return dto;
    }
}