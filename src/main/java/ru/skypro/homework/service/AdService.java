package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.AdDto;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;

import java.io.IOException;

/**
 * Сервис для работы с объявлениями.
 */
public interface AdService {

    /**
     * Получает список всех объявлений.
     *
     * @return обертка {@link Ads} со списком объявлений
     */
    Ads getAllAds();

    /**
     * Создает новое объявление.
     *
     * @param createOrUpdateAd DTO с данными объявления
     * @param image            картинка объявления
     * @param username         логин автора
     * @return DTO созданного объявления
     */
    AdDto addAd(CreateOrUpdateAd createOrUpdateAd, MultipartFile image, String username);

    /**
     * Получает подробную информацию об объявлении.
     *
     * @param id идентификатор объявления
     * @return DTO с расширенной информацией
     */
    ExtendedAd getAd(Integer id);

    /**
     * Удаляет объявление. Доступно только автору или администратору.
     *
     * @param id       идентификатор объявления
     * @param username логин текущего пользователя
     */
    void removeAd(Integer id, String username);

    /**
     * Обновляет объявление. Доступно только автору или администратору.
     *
     * @param id              идентификатор объявления
     * @param createOrUpdateAd новые данные
     * @param username        логин текущего пользователя
     * @return DTO обновленного объявления
     */
    AdDto updateAd(Integer id, CreateOrUpdateAd createOrUpdateAd, String username);

    /**
     * Получает объявления текущего пользователя.
     *
     * @param username логин пользователя
     * @return обертка {@link Ads} с объявлениями пользователя
     */
    Ads getAdsMe(String username);

    /**
     * Обновляет картинку объявления. Доступно только автору или администратору.
     *
     * @param id       идентификатор объявления
     * @param image    новая картинка
     * @param username логин текущего пользователя
     * @throws IOException при ошибке сохранения файла
     */
    void updateAdImage(Integer id, MultipartFile image, String username) throws IOException;
}
