package ru.skypro.homework.service;

import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.UserDto;

public interface UserService {
    UserDto getUser(String username);

    UpdateUser updateUser(String username, UpdateUser updateUser);

    void changePassword(String username, String oldPassword, String newPassword);
}