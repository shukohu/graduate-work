package ru.skypro.homework.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.skypro.homework.service.AdService;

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
    void deleteAd_ShouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/ads/1"))
                .andExpect(status().isNoContent());
        verify(adService).deleteAd(1);
    }
}