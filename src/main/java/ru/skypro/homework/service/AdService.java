package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.AdDto;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;

import java.io.IOException;

public interface AdService {
    Ads getAllAds();

    AdDto addAd(CreateOrUpdateAd createOrUpdateAd, MultipartFile image, String username);

    ExtendedAd getAd(Integer id);

    void removeAd(Integer id, String username);

    AdDto updateAd(Integer id, CreateOrUpdateAd createOrUpdateAd, String username);

    Ads getAdsMe(String username);

    void updateAdImage(Integer id, MultipartFile image, String username) throws IOException;
}
