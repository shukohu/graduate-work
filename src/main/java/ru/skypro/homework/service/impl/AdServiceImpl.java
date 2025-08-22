package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.*;
import org.springframework.security.access.AccessDeniedException;
import ru.skypro.homework.exception.NotFoundException;
import ru.skypro.homework.mapper.AdMapper;
import ru.skypro.homework.model.AdEntity;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AdService;

import java.util.List;
/**
 * Сервис для работы с объявлениями
 * Обеспечивает создание, получение, обновление и удаление объявлений
 */

@Service
@RequiredArgsConstructor
public class AdServiceImpl implements AdService {
    private final AdRepository adRepository;
    private final AdMapper adMapper;
    private final UserRepository userRepository;

    @Override
    public AdsDto getAllAds() {
        List<AdDto> list = adRepository.findAll().stream().map(adMapper::toDto).toList();
        AdsDto dto = new AdsDto();
        dto.setCount(list.size());
        dto.setResults(list);
        return dto;
    }
    /**
     * Создание нового объявления
     *
     * @param dto DTO объект с данными для создания объявления
     * @param username имя пользователя, создающего объявление
     * @param imageFileName имя файла изображения
     * @return созданное объявление в формате DTO
     * @throws NotFoundException если пользователь не найден
     */

    @Override
    public AdDto addAd(CreateOrUpdateAdDto dto, String username, String imageFileName) {
        UserEntity author = userRepository.findByEmail(username).orElseThrow(() -> new NotFoundException("user not found"));
        AdEntity ad = adMapper.toEntity(dto);
        ad.setAuthor(author);
        ad.setImage(imageFileName);
        return adMapper.toDto(adRepository.save(ad));
    }

    /**
     * Получение расширенной информации об объявлении
     *
     * @param id идентификатор объявления
     * @return DTO с расширенной информацией об объявлении
     * @throws NotFoundException если объявление не найдено
     */

    @Override
    public ExtendedAdDto getAd(Integer id) {
        AdEntity ad = adRepository.findById(id).orElseThrow(() -> new NotFoundException("ad not found"));
        return adMapper.toExtendedDto(ad);
    }
    /**
     * Обновление объявления
     *
     * @param id идентификатор объявления
     * @param dto DTO с обновленными данными
     * @param username имя пользователя, выполняющего обновление
     * @return обновленное объявление в формате DTO
     * @throws NotFoundException если объявление не найдено
     * @throws AccessDeniedException если недостаточно прав для обновления
     */

    @Override
    public AdDto updateAd(Integer id, CreateOrUpdateAdDto dto, String username) {
        AdEntity ad = adRepository.findById(id).orElseThrow(() -> new NotFoundException("ad not found"));
        if (!isOwnerOrAdmin(ad, username)) {
            throw new AccessDeniedException("forbidden");
        }
        ad.setTitle(dto.getTitle());
        ad.setDescription(dto.getDescription());
        ad.setPrice(dto.getPrice());
        return adMapper.toDto(adRepository.save(ad));
    }
    /**
     * Получение объявлений текущего пользователя
     *
     * @param username имя пользователя
     * @return DTO со списком объявлений пользователя и их количеством
     * @throws NotFoundException если пользователь не найден
     */

    @Override
    public AdsDto getMyAds(String username) {
        UserEntity user = userRepository.findByEmail(username).orElseThrow(() -> new NotFoundException("user not found"));
        List<AdDto> list = adRepository.findAllByAuthor(user).stream().map(adMapper::toDto).toList();
        AdsDto dto = new AdsDto();
        dto.setCount(list.size());
        dto.setResults(list);
        return dto;
    }
    /**
     * Обновление изображения объявления
     *
     * @param id идентификатор объявления
     * @param username имя пользователя
     * @param newImageFileName новое имя файла изображения
     * @return имя обновленного файла изображения
     * @throws NotFoundException если объявление не найдено
     * @throws AccessDeniedException если недостаточно прав для обновления
     */

    @Override
    public String updateAdImage(Integer id, String username, String newImageFileName) {
        AdEntity ad = adRepository.findById(id).orElseThrow(() -> new NotFoundException("ad not found"));
        if (!isOwnerOrAdmin(ad, username)) {
            throw new AccessDeniedException("forbidden");
        }
        ad.setImage(newImageFileName);
        adRepository.save(ad);
        return newImageFileName;
    }
    /**
     * Получение объявления по идентификатору
     *
     * @param id идентификатор объявления
     * @return сущность объявления
     * @throws NotFoundException если объявление не найдено
     */

    @Override
    public AdEntity getAdById(int i) {
        return adRepository.findById(i)
                .orElseThrow(() -> new NotFoundException("Ad not found with id: " + i));
    }
    /**
     * Удаление объявления
     *
     * @param id идентификатор объявления
     * @throws NotFoundException если объявление не найдено
     */

    @Override
    public void deleteAd(int i) {
        AdEntity ad = adRepository.findById(i)
                .orElseThrow(() -> new NotFoundException("Ad not found with id: " + i));
        adRepository.delete(ad);
    }
    /**
     * Создание объявления (альтернативная реализация)
     *
     * @param any объект с данными объявления
     * @param s имя пользователя
     * @return созданное объявление
     */

    @Override
    public AdDto createAd(CreateOrUpdateAdDto dto, String username) {
        UserEntity author = userRepository.findByEmail(username)
                .orElseThrow(() -> new NotFoundException("User not found"));
        AdEntity ad = adMapper.toEntity(dto);
        ad.setAuthor(author);
        ad.setImage("/images/default.jpg");
        AdEntity savedAd = adRepository.save(ad);
        return adMapper.toDto(savedAd);
    }
    /**
     * Удаление объявления с проверкой прав
     *
     * @param id идентификатор объявления
     * @param username имя пользователя
     * @throws NotFoundException если объявление не найдено
     * @throws AccessDeniedException если недостаточно прав для удаления
     */


    @Override
    public void deletedAd(Integer id, String username) {
        AdEntity ad = adRepository.findById(id).orElseThrow(() -> new NotFoundException("ad not found"));
        if (!isOwnerOrAdmin(ad, username)) {
            throw new AccessDeniedException("forbidden");
        }
        adRepository.delete(ad);
    }
    /**
     * Проверка прав пользователя на операцию с объявлением
     *
     * @param ad объявление
     * @param username имя пользователя
     * @return true если пользователь является владельцем или администратором
     */


    private boolean isOwnerOrAdmin(AdEntity ad, String username) {
        if (ad.getAuthor().getEmail().equals(username)) return true;
        return userRepository.findByEmail(username).map(u -> u.getRole().name().equals("Admin")).orElse(false);
    }
}
