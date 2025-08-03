package ru.skypro.homework.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.skypro.homework.dto.AdsDto;
import ru.skypro.homework.model.AdEntity;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.service.impl.AdServiceImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdServiceImplTest {
    @Mock
    private AdRepository adRepository;
    @InjectMocks
    private AdServiceImpl adService;

    @Test
    void getAllAds_ShouldReturnCorrectCount() {
        when(adRepository.findAll()).thenReturn(List.of(new AdEntity(), new AdEntity()));
        AdsDto result = adService.getAllAds();
        assertEquals(2, result.getCount());
    }
}
