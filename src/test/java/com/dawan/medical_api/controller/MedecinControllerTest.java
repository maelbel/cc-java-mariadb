package com.dawan.medical_api.controller;

import com.dawan.medical_api.entity.Medecin;
import com.dawan.medical_api.service.MedecinService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.hasSize;

@WebMvcTest(controllers = MedecinController.class)
@WithMockUser
class MedecinControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MedecinService medecinService;

    private Medecin m1;

    @BeforeEach
    void setUp() {
        m1 = new Medecin();
        m1.setMatricule(1L);
        m1.setNomMED("Dr Strange");
    }

    @Test
    void list_returnsMedecins() throws Exception {
        when(medecinService.getAllMedecins()).thenReturn(List.of(m1));

        mockMvc.perform(get("/medecins"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }
}
