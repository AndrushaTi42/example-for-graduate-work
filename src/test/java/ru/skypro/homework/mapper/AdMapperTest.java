package ru.skypro.homework.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import ru.skypro.homework.dto.AdDto;
import ru.skypro.homework.model.Ad;
import ru.skypro.homework.model.User;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AdMapperTest {

    private final AdMapper adMapper = Mappers.getMapper(AdMapper.class);

    @Test
    void shouldMapAdToAdDto() {

        User author = new User();
        author.setId(10);

        Ad ad = new Ad();
        ad.setPk(1);
        ad.setTitle("Гараж");
        ad.setAuthor(author);
        ad.setImagePath("/images/test.jpg");


        AdDto dto = adMapper.toDto(ad);


        assertEquals(1, dto.getPk());
        assertEquals("Гараж", dto.getTitle());
        assertEquals(10, dto.getAuthor());
        assertEquals("/images/test.jpg", dto.getImage());
    }
}
