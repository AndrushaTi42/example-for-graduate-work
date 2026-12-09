package ru.skypro.homework.service;

import ru.skypro.homework.dto.CommentDto;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;

public interface CommentService {
    Comments getComments(Integer adId);

    CommentDto addComment(Integer adId, CreateOrUpdateComment createComment, String username);

    void deleteComment(Integer adId, Integer commentId, String username);

    CommentDto updateComment(Integer adId, Integer commentId, CreateOrUpdateComment updateComment, String username);
}
