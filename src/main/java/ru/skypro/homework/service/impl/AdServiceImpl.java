package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.model.AdEntity;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.service.AdService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdServiceImpl implements AdService {
    private final AdRepository adRepository;

    @Override
    public AdsDto getAllAds() {
        List<AdDto> ads = adRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());

        AdsDto result = new AdsDto();
        result.setCount(ads.size());
        result.setResults(ads);
        return result;
    }

    @Override
    public AdDto createAd(CreateOrUpdateAdDto properties, MultipartFile image) {
        return null;
    }

    @Override
    public void deleteAd(Integer id) {
        adRepository.deleteById(id);
    }

    private AdDto mapToDto(AdEntity entity) {
        AdDto dto = new AdDto();
        dto.setPk(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setPrice(entity.getPrice());
        if (entity.getAuthor() != null) {
            dto.setAuthor(entity.getAuthor().getId());
        }
        return dto;
    }
}
