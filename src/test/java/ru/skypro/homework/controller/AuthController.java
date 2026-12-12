package ru.skypro.homework.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ru.skypro.homework.service.AuthService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @Test
    void register_ShouldReturnCreated() throws Exception {
        when(authService.register(any())).thenReturn(true);

        String jsonBody = "{\"username\":\"test@mail.ru\"," +
                "\"password\":\"password123\"," +
                "\"firstName\":\"Ivan\"," +
                "\"lastName\":\"Ivanov\"," +
                "\"phone\":\"+79991234567\"," +
                "\"role\":\"USER\"}";

        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonBody))
                .andExpect(status().isCreated());
    }

    @Test
    void login_WithBadCredentials_ShouldReturnUnauthorized() throws Exception {
        when(authService.login(any(), any())).thenReturn(false);

        String jsonBody = "{\"username\":\"wrong@mail.ru\",\"password\":\"wrongpass\"}";

        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonBody))
                .andExpect(status().isUnauthorized());
    }
}
