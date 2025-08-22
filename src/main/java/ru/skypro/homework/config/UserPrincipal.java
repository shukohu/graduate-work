package ru.skypro.homework.config;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.model.UserEntity;

import java.util.Collection;
import java.util.List;

/**
 * Кастомная реализация UserDetails для Spring Security
 * Обеспечивает интеграцию сущности UserEntity с Spring Security
 */


 @RequiredArgsConstructor
public class UserPrincipal implements UserDetails {
    private final UserEntity user;


    /**
     * Получение authorities (ролей) пользователя
     *
     * @return коллекция granted authorities
     */

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Role role = user.getRole();
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

/**
 * Получение пароля пользователя
 *
 * @return зашифрованный пароль
 * Получение имени пользователя
 * @return email пользователя
 *
 *Проверка, не истек ли срок действия аккаунта
 *  @return true если аккаунт действителен
 *
 *  Проверка, не заблокирован ли аккаунт
 *  @return true если аккаунт не заблокирован
 *
 *  Проверка, не истек ли срок действия учетных данных
 *  @return true если учетные данные действительны
 *
 *  Проверка, активен ли аккаунт
 *  @return true если аккаунт активен
 *
 *  Получение идентификатора пользователя
 *  @return ID пользователя
 */

    @Override public String getPassword() { return user.getPassword(); }
    @Override public String getUsername() { return user.getEmail(); }
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }

    public Integer getId() { return user.getId(); }
}
