package com.lookgestion.auth.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    //  Test: registro de usuario
    @Test
    void testRegisterUser() throws Exception {
        String json = """
                {
                    "email": "usuario@test.com",
                    "password": "123456",
                    "fullName": "Usuario Test"
                }
                """;

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists())
                .andExpect(jsonPath("$.email").value("usuario@test.com"))
                .andExpect(jsonPath("$.fullName").value("Usuario Test"));
    }

    //  Test: login de usuario
    @Test
    void testLoginUser() throws Exception {
        String json = """
                {
                    "email": "admin@lookgestion.com",
                    "password": "admin123"
                }
                """;

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists())
                .andExpect(jsonPath("$.email").value("admin@lookgestion.com"))
                .andExpect(jsonPath("$.fullName").exists());
    }
}
