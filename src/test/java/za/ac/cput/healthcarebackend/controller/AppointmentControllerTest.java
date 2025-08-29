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
import za.ac.cput.healthcarebackend.dto.AppointmentRequest;
import za.ac.cput.healthcarebackend.entity.Appointment;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.service.AppointmentService;
import za.ac.cput.healthcarebackend.service.UserService;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.ArgumentMatchers.any;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AppointmentControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private AppointmentService appointmentService;
    @MockBean
    private UserService userService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAppointmentsShouldReturnOk() throws Exception {
        Mockito.when(appointmentService.getAppointmentsForUser(1L)).thenReturn(Collections.emptyList());
        mockMvc.perform(get("/api/appointments")
                .sessionAttr("userId", 1L))
                .andExpect(status().isOk());
    }

    @Test
    void addAppointmentShouldReturnOk() throws Exception {
        AppointmentRequest req = new AppointmentRequest();
        req.setDoctor("Dr. Smith");
        req.setDepartment("Cardiology");
        req.setDate(LocalDateTime.now());
        req.setStatus("Scheduled");
        User user = User.builder().id(1L).build();
        Mockito.when(userService.findById(1L)).thenReturn(java.util.Optional.of(user));
        Mockito.when(appointmentService.addAppointment(any(Long.class), any(Appointment.class))).thenReturn(new Appointment());
        mockMvc.perform(post("/api/appointments")
                .sessionAttr("userId", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());
    }
}
