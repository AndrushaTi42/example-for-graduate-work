package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.skypro.homework.dto.AdDto;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;

@Mapper(componentModel = "spring")
public interface AdMapper {

    @Mapping(target = "author", source = "author.id")
    @Mapping(target = "image", source = "imagePath")
    AdDto toDto(ru.skypro.homework.model.Ad ad);

    @Mapping(target = "authorFirstName", source = "author.firstName")
    @Mapping(target = "authorLastName", source = "author.lastName")
    @Mapping(target = "email", source = "author.username")
    @Mapping(target = "phone", source = "author.phone")
    @Mapping(target = "image", source = "imagePath")
    ExtendedAd toExtendedAd(ru.skypro.homework.model.Ad ad);

    @Mapping(target = "pk", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "comments", ignore = true)
    @Mapping(target = "imagePath", ignore = true)
    ru.skypro.homework.model.Ad toEntity(CreateOrUpdateAd createOrUpdateAd);

    @Mapping(target = "pk", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "comments", ignore = true)
    @Mapping(target = "imagePath", ignore = true)
    void updateAdFromDto(CreateOrUpdateAd dto, @MappingTarget ru.skypro.homework.model.Ad ad);
}
