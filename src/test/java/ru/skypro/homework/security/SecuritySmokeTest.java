package ru.skypro.homework.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class SecuritySmokeTest {

    @Autowired
    MockMvc mvc;

    @Test
    void unauthenticated_canGetAdsList() throws Exception {
        mvc.perform(get("/ads")).andExpect(status().isOk());
    }

    @Test
    void unauthenticated_cannotGetCurrentUser() throws Exception {
        mvc.perform(get("/user/me")).andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(username = "user@mail.com", roles = {"User"})
    void authenticated_canAccessProtected() throws Exception {
        mvc.perform(get("/user/me")).andExpect(status().isOk());
    }

    @Test
    void login_without_basic_header_returns401() throws Exception {
        mvc.perform(post("/login").contentType(MediaType.APPLICATION_JSON)).andExpect(status().isUnauthorized());
    }
}
