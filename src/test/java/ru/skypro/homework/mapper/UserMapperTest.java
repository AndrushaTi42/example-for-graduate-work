package ru.skypro.homework.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import ru.skypro.homework.dto.UserDto;
import ru.skypro.homework.model.User;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class UserMapperTest {

    private final UserMapper userMapper = Mappers.getMapper(UserMapper.class);

    @Test
    void shouldMapUserToUserDto() {
        User user = new User();
        user.setId(1);
        user.setUsername("test@mail.ru");
        user.setFirstName("Иван");
        user.setImagePath("/images/avatar.jpg");

        UserDto dto = userMapper.toDto(user);

        assertNotNull(dto);
        assertEquals(1, dto.getId());
        assertEquals("test@mail.ru", dto.getEmail());
        assertEquals("Иван", dto.getFirstName());
        assertEquals("/images/avatar.jpg", dto.getImage());
    }
}
