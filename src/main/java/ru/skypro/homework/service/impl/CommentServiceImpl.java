package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.mapper.CommentMapper;
import ru.skypro.homework.model.Ad;
import ru.skypro.homework.model.Comment;
import ru.skypro.homework.model.User;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.CommentRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.CommentService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    @Override
    public Comments getComments(Integer adId) {
        List<Comment> comments = commentRepository.findAllByAdPk(adId);
        List<CommentDto> dtoComments = comments.stream()
                .map(commentMapper::toDto)
                .collect(Collectors.toList());

        Comments response = new Comments();
        response.setCount(dtoComments.size());
        response.setResults(dtoComments);
        return response;
    }

    @Override
    public CommentDto addComment(Integer adId, CreateOrUpdateComment createComment, String username) {
        Ad ad = adRepository.findById(adId)
                .orElseThrow(() -> {
                    log.error("Не найдено объявлений по идентификатору {} ", adId);
                   return new RuntimeException("Ad not found");
                });
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.error("Пользователь с логином {} не найден", username);
                    return new RuntimeException("User not found");
                });

        Comment comment = commentMapper.toEntity(createComment);
        comment.setAd(ad);
        comment.setAuthor(author);
        comment.setCreatedAt(LocalDateTime.now());

        Comment savedComment = commentRepository.save(comment);
        return commentMapper.toDto(savedComment);
    }

    @Override
    public void deleteComment(Integer adId, Integer commentId, String username) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> {
                    log.error("Комментарий с id {} не найден",commentId);
                    return new RuntimeException("Comment not found");
                });
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.error("Пользователь с логином {} не найден", username);
                    return new RuntimeException("User not found");
                });


        if (!comment.getAuthor().getId().equals(user.getId()) && user.getRole() != Role.ADMIN) {
            log.warn("Пользователь {} попытался удалить чужой комментарий {}", username, commentId);
            throw new AccessDeniedException("Вы не можете удалить чужой комментарий");
        }

        commentRepository.delete(comment);
    }

    @Override
    public CommentDto updateComment(Integer adId, Integer commentId, CreateOrUpdateComment updateComment, String username) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> {
                    log.error("Комментарий с id {} не найден",commentId);
                    return new RuntimeException("Comment not found");
                });
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.error("Пользователь с логином {} не найден", username);
                    return new RuntimeException("User not found");
                });


        if (!comment.getAuthor().getId().equals(user.getId()) && user.getRole() != Role.ADMIN) {
            log.warn("Пользователь {} попытался редактировать чужой комментарий {}", username, commentId);
            throw new AccessDeniedException("Вы не можете редактировать чужой комментарий");
        }

        commentMapper.updateCommentFromDto(updateComment, comment);
        Comment updatedComment = commentRepository.save(comment);
        return commentMapper.toDto(updatedComment);
    }
}
