package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Модель данных для создания или обновления комментария")
public class CreateOrUpdateComment {
    @Schema(description = "текст комментария", minLength = 2, maxLength = 128, requiredMode = Schema.RequiredMode.REQUIRED)
    private String text;
}