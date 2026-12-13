package ru.skypro.homework.service;

import ru.skypro.homework.dto.CommentDto;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;

/**
 * Сервис для работы с комментариями к объявлениям.
 */
public interface CommentService {

    /**
     * Получает список комментариев к объявлению.
     *
     * @param adId идентификатор объявления
     * @return обертка {@link Comments} со списком комментариев
     */
    Comments getComments(Integer adId);

    /**
     * Добавляет комментарий к объявлению.
     *
     * @param adId          идентификатор объявления
     * @param createComment текст комментария
     * @param username      логин автора
     * @return DTO созданного комментария
     */
    CommentDto addComment(Integer adId, CreateOrUpdateComment createComment, String username);

    /**
     * Удаляет комментарий. Доступно только автору или администратору.
     *
     * @param adId      идентификатор объявления
     * @param commentId идентификатор комментария
     * @param username  логин текущего пользователя
     */
    void deleteComment(Integer adId, Integer commentId, String username);

    /**
     * Обновляет комментарий. Доступно только автору или администратору.
     *
     * @param adId          идентификатор объявления
     * @param commentId     идентификатор комментария
     * @param updateComment новый текст комментария
     * @param username      логин текущего пользователя
     * @return DTO обновленного комментария
     */
    CommentDto updateComment(Integer adId, Integer commentId, CreateOrUpdateComment updateComment, String username);
}
