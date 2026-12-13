package ru.skypro.homework.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import ru.skypro.homework.dto.CommentDto;
import ru.skypro.homework.model.Comment;
import ru.skypro.homework.model.User;

import java.time.LocalDateTime;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CommentMapperTest {

    private final CommentMapper commentMapper = Mappers.getMapper(CommentMapper.class);

    @Test
    void shouldMapCommentToDtoWithDateConversion() {
        User author = new User();
        author.setId(5);
        author.setFirstName("Петя");
        author.setImagePath("/images/petya.jpg");

        Comment comment = new Comment();
        comment.setPk(100);
        comment.setText("Отличный гараж!");
        comment.setAuthor(author);

        LocalDateTime time = LocalDateTime.of(2024, 1, 1, 12, 0);
        comment.setCreatedAt(time);

        CommentDto dto = commentMapper.toDto(comment);

        assertNotNull(dto);
        assertEquals(100, dto.getPk());
        assertEquals("Отличный гараж!", dto.getText());
        assertEquals(5, dto.getAuthor());
        assertEquals("Петя", dto.getAuthorFirstName());
        assertEquals("/images/petya.jpg", dto.getAuthorImage());

        Long expectedMillis = time.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        assertEquals(expectedMillis, dto.getCreatedAt());
    }
}
