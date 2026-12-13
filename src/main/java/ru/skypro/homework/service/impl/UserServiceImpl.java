package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.UserDto;
import ru.skypro.homework.mapper.UserMapper;
import ru.skypro.homework.model.User;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.ImageService;
import ru.skypro.homework.service.UserService;

import java.io.IOException;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final ImageService imageService;


    @Override
    public UserDto getUser(String username) {
        return userRepository.findByUsername(username)
                .map(userMapper::toDto)
                .orElseThrow(() -> {
                    log.error("Пользователь с логином {} не найден", username);
                    return new UsernameNotFoundException("User not found: " + username);
                });
    }

    @Override
    public UpdateUser updateUser(String username, UpdateUser updateUser) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.error("Пользователь с логином {} не найден", username);
                    return new UsernameNotFoundException("User not found: " + username);
                });

        userMapper.updateUserFromDto(updateUser, user);
        userRepository.save(user);

        return userMapper.toUpdateUserDto(user);
    }

    @Override
    public void changePassword(String username, String oldPassword, String newPassword) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.error("Пользователь с логином {} не найден", username);
                    return new UsernameNotFoundException("User not found: " + username);
                });

        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            log.error("При попытке смены пароля для пользователя {}, введен неверный пароль", username);
            throw new BadCredentialsException("Неверный текущий пароль");
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    @Override
    public void updateUserImage(String username, MultipartFile image) throws IOException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.error("Пользователь с логином {} не найден", username);
                    return new UsernameNotFoundException("User not found: " + username);
                });

        String filename = imageService.saveImage(image);

        user.setImagePath("/images/" + filename);
        userRepository.save(user);
    }
}
