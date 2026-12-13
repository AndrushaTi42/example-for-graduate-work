package ru.skypro.homework.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.service.AdService;

import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AdsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AdService adService;

    @Test
    void getAllAds_ShouldReturnOk() throws Exception {

        Ads ads = new Ads();
        ads.setCount(0);
        ads.setResults(Collections.emptyList());

        when(adService.getAllAds()).thenReturn(ads);


        mockMvc.perform(get("/ads"))
                .andExpect(status().isOk());
    }

    @Test
    void addAd_WithoutAuth_ShouldReturnUnauthorized() throws Exception {

        mockMvc.perform(post("/ads")
                        .contentType("multipart/form-data"))
                .andExpect(status().isUnauthorized());
    }
}
