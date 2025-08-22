package ru.skypro.homework.service;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.skypro.homework.model.AdEntity;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.service.impl.AdServiceImpl;

import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

class AdServiceImplTest {

    @Mock
    private AdRepository adRepository;

    @InjectMocks
    private AdServiceImpl adService;

    public AdServiceImplTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAdById() {
        AdEntity ad = new AdEntity();
        ad.setId(1);
        ad.setTitle("Test Ad");

        when(adRepository.findById(1)).thenReturn(Optional.of(ad));

        AdEntity result = adService.getAdById(1);

        assertNotNull(result);
        assertEquals("Test Ad", result.getTitle());
    }
}
