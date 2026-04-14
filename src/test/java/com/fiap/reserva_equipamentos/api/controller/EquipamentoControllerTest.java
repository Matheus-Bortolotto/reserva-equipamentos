package com.fiap.reserva_equipamentos.api.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class EquipamentoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveListarEquipamentos() throws Exception {
        mockMvc.perform(get("/api/equipamentos")
                        .with(SecurityMockMvcRequestPostProcessors.httpBasic("professor", "123456")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].descricao").exists());
    }

    @Test
    void deveCriarEquipamento() throws Exception {
        mockMvc.perform(post("/api/equipamentos")
                        .with(SecurityMockMvcRequestPostProcessors.httpBasic("admin", "admin123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "descricao": "Tablet Samsung",
                                  "ativo": true
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.descricao").value("Tablet Samsung"));
    }

    @Test
    void deveValidarDescricaoObrigatoria() throws Exception {
        mockMvc.perform(post("/api/equipamentos")
                        .with(SecurityMockMvcRequestPostProcessors.httpBasic("admin", "admin123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "descricao": "",
                                  "ativo": true
                                }
                                """))
                .andExpect(status().isBadRequest());
    }
}
