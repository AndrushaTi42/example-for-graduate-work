package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.mapper.AdMapper;
import ru.skypro.homework.model.Ad;
import ru.skypro.homework.model.User;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AdService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdServiceImpl implements AdService {

    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final AdMapper adMapper;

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
                .orElseThrow(() -> new RuntimeException("User not found"));

        Ad ad = adMapper.toEntity(createOrUpdateAd);
        ad.setAuthor(author);

        ad.setImagePath("/images/placeholder.jpg");

        Ad savedAd = adRepository.save(ad);
        return adMapper.toDto(savedAd);
    }

    @Override
    public ExtendedAd getAd(Integer id) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ad not found"));
        return adMapper.toExtendedAd(ad);
    }

    @Override
    public void removeAd(Integer id, String username) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ad not found"));

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));


        if (!ad.getAuthor().getId().equals(user.getId()) && user.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Вы не можете удалить чужое объявление");
        }

        adRepository.delete(ad);
    }

    @Override
    public AdDto updateAd(Integer id, CreateOrUpdateAd createOrUpdateAd, String username) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ad not found"));

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));


        if (!ad.getAuthor().getId().equals(user.getId()) && user.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Вы не можете редактировать чужое объявление");
        }

        adMapper.updateAdFromDto(createOrUpdateAd, ad);
        Ad updatedAd = adRepository.save(ad);
        return adMapper.toDto(updatedAd);
    }

    @Override
    public Ads getAdsMe(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Ad> myAds = adRepository.findAllByAuthorId(user.getId());
        List<AdDto> dtoAds = myAds.stream()
                .map(adMapper::toDto)
                .collect(Collectors.toList());

        Ads response = new Ads();
        response.setCount(dtoAds.size());
        response.setResults(dtoAds);
        return response;
    }
}
