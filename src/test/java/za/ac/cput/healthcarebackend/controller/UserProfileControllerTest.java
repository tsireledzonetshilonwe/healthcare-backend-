package za.ac.cput.healthcarebackend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import za.ac.cput.healthcarebackend.dto.UserProfileResponse;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.service.UserService;

import java.time.LocalDate;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class UserProfileControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private UserService userService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(username = "test@example.com")
    void getProfileShouldReturnOk() throws Exception {
        User user = User.builder().id(1L).name("Test").email("test@example.com").phone("123").dob(LocalDate.of(2000,1,1)).build();
        Mockito.when(userService.findByEmail("test@example.com")).thenReturn(Optional.of(user));
        mockMvc.perform(get("/api/profile"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "test@example.com")
    void updateProfileShouldReturnOk() throws Exception {
        UserProfileResponse req = new UserProfileResponse();
        req.setId(1L);
        req.setName("Updated");
        req.setEmail("test@example.com");
        req.setPhone("456");
        req.setDob(LocalDate.of(2000,1,1));
        User user = User.builder().id(1L).name("Updated").email("test@example.com").phone("456").dob(LocalDate.of(2000,1,1)).build();
        Mockito.when(userService.findByEmail("test@example.com")).thenReturn(Optional.of(user));
        Mockito.when(userService.updateProfile(Mockito.eq(1L), Mockito.any(User.class))).thenReturn(user);
        mockMvc.perform(put("/api/profile")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());
    }
}
