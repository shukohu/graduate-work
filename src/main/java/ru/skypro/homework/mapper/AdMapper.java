package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.skypro.homework.dto.AdDto;
import ru.skypro.homework.dto.CreateOrUpdateAdDto;
import ru.skypro.homework.model.AdEntity;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface AdMapper {
    @Mapping(source = "user.id", target = "userId")
    AdDto toDto(AdEntity ad);

    @Mapping(source = "userId", target = "user.id")
    AdEntity toEntity(CreateOrUpdateAdDto dto);
}
