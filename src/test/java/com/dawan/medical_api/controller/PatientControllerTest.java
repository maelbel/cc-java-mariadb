package com.dawan.medical_api.controller;

import com.dawan.medical_api.entity.Patient;
import com.dawan.medical_api.service.PatientService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import org.mockito.ArgumentMatchers;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.hasSize;

@WebMvcTest(controllers = PatientController.class)
@WithMockUser
class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PatientService patientService;

    private Patient p1;

    @BeforeEach
    void setUp() {
        p1 = new Patient();
        p1.setNss("123");
        p1.setNomPAT("Doe");
    }

    @Test
    void list_returnsPatients() throws Exception {
        when(patientService.getAllPatients()).thenReturn(List.of(p1));

        mockMvc.perform(get("/patients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test
    void create_createsPatient() throws Exception {
        when(patientService.createPatient(ArgumentMatchers.any(Patient.class))).thenReturn(p1);

        String body = "{\"nss\":\"123\",\"nomPAT\":\"Doe\"}";

        mockMvc.perform(post("/patients")
                        .with(csrf())
                        .contentType("application/json")
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nss").value("123"));
    }
}
