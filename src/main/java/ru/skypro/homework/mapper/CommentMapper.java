package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.skypro.homework.dto.CommentDto;
import ru.skypro.homework.dto.CreateOrUpdateCommentDto;
import ru.skypro.homework.model.CommentEntity;

@Mapper(componentModel = "spring", uses = {UserMapper.class, AdMapper.class})
public interface CommentMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "ad.id", target = "adId")
    CommentDto toDto(CommentEntity comment);

    @Mapping(source = "adId", target = "ad.id")
    CommentEntity toEntity(CreateOrUpdateCommentDto dto);
}
