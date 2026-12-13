package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.model.User;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AuthService;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    @Override
    public boolean login(String userName, String password) {
        boolean isSuccess = userRepository.findByUsername(userName)
                .map(user -> encoder.matches(password, user.getPassword()))
                .orElse(false);

        if (isSuccess) {
            log.info("Успешный вход пользователя: {}", userName);
        } else {
            log.warn("Неудачная попытка входа для пользователя: {}", userName);
        }
        return isSuccess;
    }

    @Override
    public boolean register(Register register) {
        if (userRepository.findByUsername(register.getUsername()).isPresent()) {
            log.warn("При регистрации пользователь попытался указать занятое имя пользователя {}",
                    register.getUsername());
            return false;
        }


        User user = new User();
        user.setUsername(register.getUsername());
        user.setPassword(encoder.encode(register.getPassword()));
        user.setFirstName(register.getFirstName());
        user.setLastName(register.getLastName());
        user.setPhone(register.getPhone());

        user.setRole(register.getRole() != null ? register.getRole() : Role.USER);
        user.setRegDate(LocalDateTime.now());

        userRepository.save(user);
        log.info("Пользователь {} зарегистрирован", user.getUsername());
        return true;
    }
}
