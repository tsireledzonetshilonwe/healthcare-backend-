package za.ac.cput.healthcarebackend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import za.ac.cput.healthcarebackend.dto.PrescriptionRequest;
import za.ac.cput.healthcarebackend.entity.Prescription;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.service.PrescriptionService;
import za.ac.cput.healthcarebackend.service.UserService;

import java.time.LocalDate;
import java.util.Collections;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.ArgumentMatchers.any;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PrescriptionControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private PrescriptionService prescriptionService;
    @MockBean
    private UserService userService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getPrescriptionsShouldReturnOk() throws Exception {
        Mockito.when(prescriptionService.getPrescriptionsForUser(1L)).thenReturn(Collections.emptyList());
        mockMvc.perform(get("/api/prescriptions")
                .sessionAttr("userId", 1L))
                .andExpect(status().isOk());
    }

    @Test
    void addPrescriptionShouldReturnOk() throws Exception {
        PrescriptionRequest req = new PrescriptionRequest();
        req.setDoctor("Dr. Smith");
        req.setMedication("MedX");
        req.setDosage("2x daily");
        req.setStart(LocalDate.now());
        req.setEnd(LocalDate.now().plusDays(10));
        req.setStatus("Active");
        req.setNotes("Take with food");
        User user = User.builder().id(1L).build();
        Mockito.when(userService.findById(1L)).thenReturn(java.util.Optional.of(user));
        Mockito.when(prescriptionService.addPrescription(any(Long.class), any(Prescription.class))).thenReturn(new Prescription());
        mockMvc.perform(post("/api/prescriptions")
                .sessionAttr("userId", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());
    }
}
