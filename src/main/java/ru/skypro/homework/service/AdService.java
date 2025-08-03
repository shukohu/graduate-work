package ru.skypro.homework.service;

import ru.skypro.homework.dto.*;

import javax.validation.Valid;
import java.util.List;

public interface AdService {
    AdsDto getAllAds();
    AdDto createAd(CreateOrUpdateAdDto properties);
    void deleteAd(Integer id);

    AdDto getAdById(Integer id);

    AdDto updateAd(Integer id, @Valid CreateOrUpdateAdDto dto);

    List<AdDto> getAdsByUser(int i);
}
