package ru.skypro.homework.service;

import ru.skypro.homework.dto.Register;

/**
 * Сервис для аутентификации и регистрации пользователей.
 */
public interface AuthService {

    /**
     * Проверяет логин и пароль пользователя.
     *
     * @param userName логин пользователя
     * @param password пароль пользователя
     * @return true, если пароль верный, иначе false
     */
    boolean login(String userName, String password);

    /**
     * Регистрирует нового пользователя в системе.
     *
     * @param register DTO с данными для регистрации
     * @return true, если регистрация прошла успешно, иначе false
     */
    boolean register(Register register);
}
