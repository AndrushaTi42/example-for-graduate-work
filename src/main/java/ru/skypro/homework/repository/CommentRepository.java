package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.model.Comment;

import java.util.List;

/** Репозиторий для работы с комментариями в БД. */
public interface CommentRepository extends JpaRepository<Comment, Integer> {
    List<Comment> findAllByAdPk(Integer adPk);
}
