package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.service.AdService;
import ru.skypro.homework.service.ImageService;


@Tag(name = "Объявления")
@RestController
@RequestMapping("/ads")
@RequiredArgsConstructor
public class AdController {
    private final AdService adService;
    private final ImageService imageService;

    @Operation(summary = "Получение всех объявлений")
    @GetMapping
    public AdsDto getAllAds() {
        return adService.getAllAds();
    }

    @Operation(summary = "Добавление объявления")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public AdDto addAd(@RequestPart("properties") CreateOrUpdateAdDto dto, @RequestPart("image") MultipartFile image,
                       Authentication authentication) throws Exception {
        String fileName = imageService.saveImage(image);
        return adService.addAd(dto, authentication.getName(), fileName);
    }

    @Operation(summary = "Получение информации об объявлении")
    @GetMapping("/{id}")
    public ExtendedAdDto getAd(@PathVariable Integer id) {
        return adService.getAd(id);
    }

    @SneakyThrows
    @Operation(summary = "Удаление объявления")
    @DeleteMapping("/{id}")
    public void removeAd(@PathVariable Integer id, Authentication authentication) {
        adService.deletedAd(id, authentication.getName());
    }

    @Operation(summary = "Обновление информации об объявлении")
    @PatchMapping("/{id}")
    public AdDto updateAd(@PathVariable Integer id, @RequestBody CreateOrUpdateAdDto dto, Authentication authentication) {
        return adService.updateAd(id, dto, authentication.getName());
    }

    @Operation(summary = "Получение объявления авторизованного пользователя")
    @GetMapping("/me")
    public AdsDto getMe(Authentication authentication) {
        return adService.getMyAds(authentication.getName());
    }

    @Operation(summary = "Обновление картинки объявления")
    @PatchMapping(value = "/{id}/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public byte[] updateImage(@PathVariable Integer id, @RequestParam("image")MultipartFile image, Authentication authentication) throws Exception {
        String fileName = imageService.saveImage(image);
        adService.updateAdImage(id, authentication.getName(), fileName);
        return image.getBytes();
    }
}
