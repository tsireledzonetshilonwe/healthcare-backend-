package za.ac.cput.healthcarebackend.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.healthcarebackend.dto.PrescriptionRequest;
import za.ac.cput.healthcarebackend.entity.Prescription;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.service.PrescriptionService;
import za.ac.cput.healthcarebackend.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {
    private final PrescriptionService prescriptionService;
    private final UserService userService;

    private Long getUserIdFromSession(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return (session != null) ? (Long) session.getAttribute("userId") : null;
    }

    @GetMapping
    public ResponseEntity<?> getPrescriptions(HttpServletRequest request) {
        Long userId = getUserIdFromSession(request);
        if (userId == null) return ResponseEntity.status(401).build();
        List<Prescription> prescriptions = prescriptionService.getPrescriptionsForUser(userId);
        return ResponseEntity.ok(prescriptions);
    }

    @PostMapping
    public ResponseEntity<?> addPrescription(@RequestBody PrescriptionRequest req, HttpServletRequest request) {
        Long userId = getUserIdFromSession(request);
        if (userId == null) return ResponseEntity.status(401).build();
        User user = userService.findById(userId).orElseThrow();
        Prescription prescription = Prescription.builder()
                .user(user)
                .doctor(req.getDoctor())
                .medication(req.getMedication())
                .dosage(req.getDosage())
                .start(req.getStart())
                .end(req.getEnd())
                .status(req.getStatus())
                .notes(req.getNotes())
                .build();
        return ResponseEntity.ok(prescriptionService.addPrescription(userId, prescription));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePrescription(@PathVariable Long id, @RequestBody PrescriptionRequest req, HttpServletRequest request) {
        Long userId = getUserIdFromSession(request);
        if (userId == null) return ResponseEntity.status(401).build();
        Prescription updated = Prescription.builder()
                .doctor(req.getDoctor())
                .medication(req.getMedication())
                .dosage(req.getDosage())
                .start(req.getStart())
                .end(req.getEnd())
                .status(req.getStatus())
                .notes(req.getNotes())
                .build();
        return ResponseEntity.ok(prescriptionService.updatePrescription(userId, id, updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePrescription(@PathVariable Long id, HttpServletRequest request) {
        Long userId = getUserIdFromSession(request);
        if (userId == null) return ResponseEntity.status(401).build();
        prescriptionService.deletePrescription(id, userId);
        return ResponseEntity.ok().build();
    }
}
