package ru.skypro.homework.controller;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import ru.skypro.homework.dto.UpdateUserDto;
import ru.skypro.homework.dto.UserDto;
import ru.skypro.homework.service.ImageService;
import ru.skypro.homework.service.UserService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {
    @Autowired
    private MockMvc mvc;
    @MockBean
    private UserService userService;
    @MockBean
    private ImageService imageService;


    @Test
    @WithMockUser(username = "u@mail.com", roles = "User")
    void getMe_ok() throws Exception {
        Mockito.when(userService.getCurrentUser("u@mail.com")).thenReturn(new UserDto(1, "u@mail.com", "F", "L", "+7 900 999-00-00", "User", null));
        mvc.perform(get("/users/me")).andExpect(status().isOk()).andExpect(jsonPath("$.email").value("u@mail.com"));
    }

    @Test
    @WithMockUser(username = "u@mail.com", roles = "User")
    void updateMe_ok() throws Exception {
        Mockito.when(userService.updateUser(eq("u@mail.com"), any(UpdateUserDto.class))).thenReturn(new UserDto(1, "u@mail.com", "A", "B", "+7 888 000-11-11", "User", null));
        mvc.perform(patch("/users/me").contentType(MediaType.APPLICATION_JSON).content("""
                        {firstName":"A", lastName":"B","phone":"+7 888 000-11-11"}
                        """)).andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("A"))
                .andExpect(jsonPath("$.phone").value("+7 888 000-11-11"));
    }

    @Test
    void getMe_unauth_401() throws Exception {
        mvc.perform(get("/users/me")).andExpect(status().isUnauthorized());
    }
}