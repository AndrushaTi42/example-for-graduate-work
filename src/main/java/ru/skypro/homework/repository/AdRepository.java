package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.model.Ad;

import java.util.List;

/** Репозиторий для работы с объявлениями в БД. */
public interface AdRepository extends JpaRepository<Ad, Integer> {
    List<Ad> findAllByAuthorId(Integer authorId);
}
