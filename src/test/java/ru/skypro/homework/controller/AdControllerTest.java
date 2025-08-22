package ru.skypro.homework.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import ru.skypro.homework.dto.AdDto;
import ru.skypro.homework.dto.AdsDto;
import ru.skypro.homework.dto.CreateOrUpdateAdDto;
import ru.skypro.homework.service.AdService;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AdController.class)
class AdControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private AdService adService;

    @Test
    void getAllAds_ShouldReturnAdsDto() throws Exception {
        mockMvc.perform(get("/ads"))
                .andExpect(status().isOk());
        verify(adService).getAllAds();
    }

    @Test
    void deleteAd_ShouldReturnNoContent(Class<Object> auth) throws Exception {
        mockMvc.perform(delete("/ads/1"))
                .andExpect(status().isNoContent());
        verify(adService).deleteAd(1);
    }
    @Test
    void getAllAds_success() throws Exception {
        Mockito.when(adService.getAllAds()).thenReturn((AdsDto) List.of(new AdDto(), new AdDto()));

        mockMvc.perform(get("/ads"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @WithMockUser(username = "user@test.com")
    void createAd_success(ObjectMapper objectMapper) throws Exception {
        CreateOrUpdateAdDto dto = new CreateOrUpdateAdDto("Title","Desc",100);
        AdDto adDto = new AdDto();

        Mockito.when(adService.createAd(Mockito.any(), Mockito.anyString())).thenReturn(adDto);

        mockMvc.perform(post("/ads")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }
}