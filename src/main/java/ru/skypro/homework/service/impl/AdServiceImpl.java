package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.mapper.AdMapper;
import ru.skypro.homework.model.Ad;
import ru.skypro.homework.model.User;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AdService;
import ru.skypro.homework.service.ImageService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdServiceImpl implements AdService {

    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final AdMapper adMapper;
    private final ImageService imageService;

    @Override
    public Ads getAllAds() {
        List<Ad> allAds = adRepository.findAll();
        List<AdDto> dtoAds = allAds.stream()
                .map(adMapper::toDto)
                .collect(Collectors.toList());

        Ads response = new Ads();
        response.setCount(dtoAds.size());
        response.setResults(dtoAds);
        return response;
    }

    @Override
    public AdDto addAd(CreateOrUpdateAd createOrUpdateAd, MultipartFile image, String username) {
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.error("Пользователь с логином {} не найден", username);
                    return new UsernameNotFoundException("User not found: " + username);
                });

        Ad ad = adMapper.toEntity(createOrUpdateAd);
        ad.setAuthor(author);

        try {
            String filename = imageService.saveImage(image);
            ad.setImagePath("/images/" + filename);
        } catch (IOException e) {
            log.error("Ошибка при сохранении картинки", e);
            throw new RuntimeException("Ошибка при сохранении картинки", e);
        }

        Ad savedAd = adRepository.save(ad);
        log.info("Пользователь {} успешно создал объявление с ID {}", username, savedAd.getPk());
        return adMapper.toDto(savedAd);
    }

    @Override
    public ExtendedAd getAd(Integer id) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("По id {} не найдено объявлений", id);
                   return new RuntimeException("Ad not found");
                });
        return adMapper.toExtendedAd(ad);
    }

    @Override
    public void removeAd(Integer id, String username) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("По id {} не найдено объявлений", id);
                    return new RuntimeException("Ad not found");
                });

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.error("Пользователь с логином {} не найден", username);
                    return new UsernameNotFoundException("User not found: " + username);
                });


        if (!ad.getAuthor().getId().equals(user.getId()) && user.getRole() != Role.ADMIN) {
            log.warn("Пользователь {} пытался удалить чужое объявление с ID {}", username, id);
            throw new AccessDeniedException("Вы не можете удалить чужое объявление");
        }

        adRepository.delete(ad);
        log.info("Пользователь {} успешно удалил объявление с ID {}", username, id);
    }

    @Override
    public AdDto updateAd(Integer id, CreateOrUpdateAd createOrUpdateAd, String username) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("По id {} не найдено объявлений", id);
                    return new RuntimeException("Ad not found");
                });

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.error("Пользователь с логином {} не найден", username);
                    return new UsernameNotFoundException("User not found: " + username);
                });


        if (!ad.getAuthor().getId().equals(user.getId()) && user.getRole() != Role.ADMIN) {
            log.warn("Пользователь {} попытался отредактировать чужое объявление с id {}", username, id);
            throw new AccessDeniedException("Вы не можете редактировать чужое объявление");
        }

        adMapper.updateAdFromDto(createOrUpdateAd, ad);
        Ad updatedAd = adRepository.save(ad);
        log.info("Пользователь {} успешно обновил объявление с ID {}", username, id);
        return adMapper.toDto(updatedAd);
    }

    @Override
    public Ads getAdsMe(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.error("Пользователь с логином {} не найден", username);
                    return new UsernameNotFoundException("User not found: " + username);
                });

        List<Ad> myAds = adRepository.findAllByAuthorId(user.getId());
        List<AdDto> dtoAds = myAds.stream()
                .map(adMapper::toDto)
                .collect(Collectors.toList());

        Ads response = new Ads();
        response.setCount(dtoAds.size());
        response.setResults(dtoAds);
        return response;
    }

    @Override
    public void updateAdImage(Integer id, MultipartFile image, String username) throws IOException {
        Ad ad = adRepository.findById(id).orElseThrow(() -> {
            log.error("По id {} не найдено объявлений", id);
            return new RuntimeException("Ad not found");
        });
        User user = userRepository.findByUsername(username).orElseThrow(() -> {
            log.error("Пользователь с логином {} не найден", username);
            return new UsernameNotFoundException("User not found: " + username);
        });

        if (!ad.getAuthor().getId().equals(user.getId()) && user.getRole() != Role.ADMIN) {
            log.warn("Пользователь {} попытался отредактировать чужое объявление с id {}", username, id);
            throw new AccessDeniedException("Вы не можете редактировать чужое объявление");
        }

        String filename = imageService.saveImage(image);
        ad.setImagePath("/images/" + filename);
        adRepository.save(ad);
        log.info("Пользователь {} успешно обновил картинку объявления с ID {}", username, id);
    }
}
