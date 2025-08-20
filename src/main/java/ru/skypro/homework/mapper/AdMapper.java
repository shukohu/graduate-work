package ru.skypro.homework.mapper;

import org.mapstruct.*;
import ru.skypro.homework.dto.AdDto;
import ru.skypro.homework.dto.CreateOrUpdateAdDto;
import ru.skypro.homework.dto.ExtendedAdDto;
import ru.skypro.homework.model.AdEntity;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface AdMapper {
    @Mapping(source = "user.id", target = "userId")
    AdDto toDto(AdEntity ad);

    @Mapping(source = "userId", target = "user.id")
    AdEntity toEntity(CreateOrUpdateAdDto dto);

    @Mapping(target = "author", source = "author.id")
    @Mapping(target = "pk", source = "pk")
    AdDto toAdDto(AdEntity entity);

    @Mapping(target = "pk", source = "pk")
    @Mapping(target = "authorFirstName", source = "author.firstName")
    @Mapping(target = "authorLastName", source = "author.lastName")
    @Mapping(target = "email", source = "author.email")
    @Mapping(target = "phone", source = "author.phone")
    ExtendedAdDto toExtendedDto(AdEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(@MappingTarget AdEntity entity, CreateOrUpdateAdDto dto);
}
