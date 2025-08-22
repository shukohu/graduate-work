package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.testng.ITestResult;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Schema(description = "Информация о пользователе")
public class UserDto {
    @Schema(description = "ID пользователя")
    private Integer id;

    @Schema(description = "Email")
    private String email;

    @Schema(description = "Имя")
    private String firstName;

    @Schema(description = "Фамилия")
    private String lastName;

    @Schema(description = "Телефон")
    private String phone;

    @Schema(description = "Роль")
    private Role role;

    @Schema(description = "Ссылка на аватар")
    private String image;

    public UserDto(int id, String mail, String f, String l, String phone, String user, Object image) {
    }

    public static ITestResult builder() {
            return null;
    }
}
