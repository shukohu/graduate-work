package ru.skypro.homework.service;

import ru.skypro.homework.dto.*;
import ru.skypro.homework.model.AdEntity;

import javax.validation.Valid;

public interface AdService {
    AdsDto getAllAds();

    void deletedAd(Integer id, String username);

    AdDto createAd(@Valid CreateOrUpdateAdDto dto, String name);

    AdDto addAd(CreateOrUpdateAdDto dto, String name, String fileName);

    ExtendedAdDto getAd(Integer id);

    AdDto updateAd(Integer id, CreateOrUpdateAdDto dto, String username);

    AdsDto getMyAds(String username);

    String updateAdImage(Integer id, String name, String fileName);

    AdEntity getAdById(int i);
}
