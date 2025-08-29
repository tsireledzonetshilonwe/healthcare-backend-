package za.ac.cput.healthcarebackend.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.healthcarebackend.dto.AppointmentRequest;
import za.ac.cput.healthcarebackend.entity.Appointment;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.service.AppointmentService;
import za.ac.cput.healthcarebackend.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;
    private final UserService userService;

    private Long getUserIdFromSession(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return (session != null) ? (Long) session.getAttribute("userId") : null;
    }

    @GetMapping
    public ResponseEntity<?> getAppointments(HttpServletRequest request) {
        Long userId = getUserIdFromSession(request);
        if (userId == null) return ResponseEntity.status(401).build();
        List<Appointment> appointments = appointmentService.getAppointmentsForUser(userId);
        return ResponseEntity.ok(appointments);
    }

    @PostMapping
    public ResponseEntity<?> addAppointment(@RequestBody AppointmentRequest req, HttpServletRequest request) {
        Long userId = getUserIdFromSession(request);
        if (userId == null) return ResponseEntity.status(401).build();
        User user = userService.findById(userId).orElseThrow();
        Appointment appointment = Appointment.builder()
                .user(user)
                .doctor(req.getDoctor())
                .department(req.getDepartment())
                .date(req.getDate())
                .status(req.getStatus())
                .build();
        return ResponseEntity.ok(appointmentService.addAppointment(userId, appointment));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAppointment(@PathVariable Long id, @RequestBody AppointmentRequest req, HttpServletRequest request) {
        Long userId = getUserIdFromSession(request);
        if (userId == null) return ResponseEntity.status(401).build();
        Appointment updated = Appointment.builder()
                .doctor(req.getDoctor())
                .department(req.getDepartment())
                .date(req.getDate())
                .status(req.getStatus())
                .build();
        return ResponseEntity.ok(appointmentService.updateAppointment(userId, id, updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAppointment(@PathVariable Long id, HttpServletRequest request) {
        Long userId = getUserIdFromSession(request);
        if (userId == null) return ResponseEntity.status(401).build();
        appointmentService.deleteAppointment(id, userId);
        return ResponseEntity.ok().build();
    }
}
