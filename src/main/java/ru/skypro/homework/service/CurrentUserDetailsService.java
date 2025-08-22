package ru.skypro.homework.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.UserRepository;
/**
 * Сервис для загрузки данных пользователя Spring Security
 * Реализует интеграцию с Spring Security для аутентификации
 *
 */

 @Service
@RequiredArgsConstructor
public class CurrentUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    /**
     * Загрузка пользователя по имени пользователя (email)
     *
     * @param username имя пользователя (email)
     * @return UserDetails объект для Spring Security
     * @throws UsernameNotFoundException если пользователь не найден
     */

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
        return org.springframework.security.core.userdetails.User.builder().username(user.getUsername())
                .password(user.getPassword())
                .roles(String.valueOf(user.getRole()))
                .build();
    }
}
