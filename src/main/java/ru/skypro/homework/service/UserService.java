package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.UserDto;

import java.io.IOException;

/**
 * Сервис для работы с профилями пользователей.
 */
public interface UserService {

    /**
     * Получает информацию о пользователе по логину.
     *
     * @param username логин пользователя
     * @return DTO пользователя
     */
    UserDto getUser(String username);

    /**
     * Обновляет информацию о пользователе.
     *
     * @param username   логин пользователя
     * @param updateUser DTO с новыми данными
     * @return обновленный DTO пользователя
     */
    UpdateUser updateUser(String username, UpdateUser updateUser);

    /**
     * Меняет пароль пользователя.
     *
     * @param username    логин пользователя
     * @param oldPassword текущий пароль
     * @param newPassword новый пароль
     */
    void changePassword(String username, String oldPassword, String newPassword);

    /**
     * Обновляет аватар пользователя.
     *
     * @param username логин пользователя
     * @param image    новый файл аватара
     * @throws IOException при ошибке сохранения файла
     */
    void updateUserImage(String username, MultipartFile image) throws IOException;
}