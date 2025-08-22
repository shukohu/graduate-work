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
    @Mapping(target = "authorFirstName", source = "author.firstName")
    @Mapping(target = "pk", source = "id")
    @Mapping(target = "text", source = "text")
    @Mapping(target = "authorImage", expression = "java(entity.getAuthor().getImage()==null?null:\"/images/\"+entity.getAuthor().getImage())")
    CommentDto toDto(CommentEntity comment);


    @Mapping(source = "adId", target = "ad.id")
    @Mapping(target = "ad", ignore = true)
    @Mapping(target = "id",ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    CommentEntity toEntity(CreateOrUpdateCommentDto dto);
}
