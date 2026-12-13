package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * Сервис для сохранения и получения файлов картинок.
 */
public interface ImageService {

    /**
     * Сохраняет картинку на диск.
     *
     * @param image файл картинки
     * @return имя сохраненного файла
     * @throws IOException при ошибке ввода-вывода
     */
    String saveImage(MultipartFile image) throws IOException;

    /**
     * Получает картинку по имени файла.
     *
     * @param filename имя файла
     * @return массив байтов картинки
     * @throws IOException если файл не найден или произошла ошибка чтения
     */
    byte[] getImage(String filename) throws IOException;
}