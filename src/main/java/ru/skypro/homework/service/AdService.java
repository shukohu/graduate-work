package ru.skypro.homework.service;

import ru.skypro.homework.dto.*;
import ru.skypro.homework.model.AdEntity;

/**
 * Интерфейс сервиса для работы с объявлениями
 * Определяет контракт для операций с объявлениями
 *
 * @author SkyPro Team
 * @version 1.0
 */


public interface AdService {

    /**
     * Получение всех объявлений
     *
     * @return DTO с списком всех объявлений
     */

    AdsDto getAllAds();

    /**
     * Создание нового объявления
     *
     * @param dto DTO с данными объявления
     * @param username имя пользователя
     * @param imageFileName имя файла изображения
     * @return созданное объявление в формате DTO
     */

    AdDto createAd(CreateOrUpdateAdDto dto, String username);

    void deletedAd(Integer id, String username);

    AdDto addAd(CreateOrUpdateAdDto dto, String name, String fileName);
    /**
     * Получение расширенной информации об объявлении
     *
     * @param id идентификатор объявления
     * @return DTO с расширенной информацией
     */

    ExtendedAdDto getAd(Integer id);

    AdDto updateAd(Integer id, CreateOrUpdateAdDto dto, String username);

    AdsDto getMyAds(String username);

    String updateAdImage(Integer id, String name, String fileName);

    AdEntity getAdById(int i);

    void deleteAd(int i);

}
