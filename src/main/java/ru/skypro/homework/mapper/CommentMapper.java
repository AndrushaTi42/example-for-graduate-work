package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.CreateOrUpdateComment;

import java.time.LocalDateTime;
import java.time.ZoneId;

@Mapper(componentModel = "spring")
public interface CommentMapper {

    @Mapping(target = "author", source = "author.id")
    @Mapping(target = "authorImage", source = "author.imagePath")
    @Mapping(target = "authorFirstName", source = "author.firstName")
    Comment toDto(ru.skypro.homework.model.Comment comment);

    // Игнорируем поля, которые должны заполняться в сервисе или БД
    @Mapping(target = "pk", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "ad", ignore = true)
    ru.skypro.homework.model.Comment toEntity(CreateOrUpdateComment createOrUpdateComment);

    @Mapping(target = "pk", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "ad", ignore = true)
    void updateCommentFromDto(CreateOrUpdateComment dto, @MappingTarget ru.skypro.homework.model.Comment comment);

    // --- МЕТОДЫ ДЛЯ КОНВЕРТАЦИИ ВРЕМЕНИ ---

    // Конвертация из БД (LocalDateTime) в ответ для фронтенда (Long)
    default Long map(LocalDateTime value) {
        if (value == null) return null;
        return value.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    // Конвертация из фронтенда (Long) в БД (LocalDateTime)
    default LocalDateTime map(Long value) {
        if (value == null) return null;
        return LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(value), ZoneId.systemDefault());
    }
}
