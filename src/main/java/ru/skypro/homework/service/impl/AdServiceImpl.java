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

@Service
@RequiredArgsConstructor
public class AdServiceImpl implements AdService {
    private final AdRepository adRepository;
    private AdMapper adMapper;
    private UserRepository userRepository;

    @Override
    public AdsDto getAllAds() {
        List<AdDto> list = adRepository.findAll().stream().map(adMapper::toDto).toList();
        AdsDto dto = new AdsDto();
        dto.setCount(list.size());
        dto.setResults(list);
        return dto;
    }


    @Override
    public AdDto addAd(CreateOrUpdateAdDto dto, String username, String imageFileName) {
        UserEntity author = userRepository.findByEmail(username).orElseThrow(() -> new NotFoundException("user not found"));
        AdEntity ad = adMapper.toEntity(dto);
        ad.setAuthor(author);
        ad.setImage(imageFileName);
        return adMapper.toDto(adRepository.save(ad));
    }

    @Override
    public ExtendedAdDto getAd(Integer id) {
        AdEntity ad = adRepository.findById(id).orElseThrow(() -> new NotFoundException("ad not found"));
        return adMapper.toExtendedDto(ad);
    }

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

    @Override
    public AdsDto getMyAds(String username) {
        UserEntity user = userRepository.findByEmail(username).orElseThrow(() -> new NotFoundException("user not found"));
        List<AdDto> list = adRepository.findAllByAuthor(user).stream().map(adMapper::toDto).toList();
        AdsDto dto = new AdsDto();
        dto.setCount(list.size());
        dto.setResults(list);
        return dto;
    }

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

    @Override
    public AdEntity getAdById(int i) {
        return null;
    }

    @Override
    public void deletedAd(Integer id, String username) {
        AdEntity ad = adRepository.findById(id).orElseThrow(() -> new NotFoundException("ad not found"));
        if (!isOwnerOrAdmin(ad, username)) {
            throw new AccessDeniedException("forbidden");
        }
        adRepository.delete(ad);
    }

    @Override
    public AdDto createAd(CreateOrUpdateAdDto dto, String name) {
        return null;
    }


    private boolean isOwnerOrAdmin(AdEntity ad, String username) {
        if (ad.getAuthor().getEmail().equals(username)) return true;
        return userRepository.findByEmail(username).map(u -> u.getRole().name().equals("Admin")).orElse(false);
    }
}
