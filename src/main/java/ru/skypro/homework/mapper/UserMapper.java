package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.model.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "email", source = "username")
    @Mapping(target = "image", source = "imagePath")
    ru.skypro.homework.dto.User toDto(User user);

    @Mapping(target = "username", source = "email")
    @Mapping(target = "imagePath", source = "image")
    User toEntity(ru.skypro.homework.dto.User dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "regDate", ignore = true)
    @Mapping(target = "imagePath", ignore = true)
    User toEntity(Register register);

    UpdateUser toUpdateUserDto(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "username", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "regDate", ignore = true)
    @Mapping(target = "imagePath", ignore = true)
    void updateUserFromDto(UpdateUser updateUser, @MappingTarget User user);
}
