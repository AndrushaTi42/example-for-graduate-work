package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.UserDto;

import java.io.IOException;

public interface UserService {
    UserDto getUser(String username);

    UpdateUser updateUser(String username, UpdateUser updateUser);

    void changePassword(String username, String oldPassword, String newPassword);

    void updateUserImage(String username, MultipartFile image) throws IOException;
}