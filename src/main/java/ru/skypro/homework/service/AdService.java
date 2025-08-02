package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;

public interface AdService {
    AdsDto getAllAds();
    AdDto createAd(CreateOrUpdateAdDto properties, MultipartFile image);
    void deleteAd(Integer id);
}
