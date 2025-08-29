package za.ac.cput.healthcarebackend.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.healthcarebackend.dto.UserProfileResponse;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.service.UserService;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class UserProfileController {
    private final UserService userService;

    @GetMapping
    public ResponseEntity<?> getProfile(@AuthenticationPrincipal UserDetails principal) {
        if (principal == null) return ResponseEntity.status(401).build();
        String email = principal.getUsername();
        return userService.findByEmail(email)
                .map(user -> {
                    UserProfileResponse resp = new UserProfileResponse();
                    resp.setId(user.getId());
                    resp.setName(user.getName());
                    resp.setEmail(user.getEmail());
                    resp.setPhone(user.getPhone());
                    resp.setDob(user.getDob());
                    return ResponseEntity.ok(resp);
                })
                .orElse(ResponseEntity.status(404).build());
    }

    @PutMapping
    public ResponseEntity<?> updateProfile(@RequestBody UserProfileResponse req, @AuthenticationPrincipal UserDetails principal) {
        if (principal == null) return ResponseEntity.status(401).build();
        String email = principal.getUsername();
        User existing = userService.findByEmail(email).orElse(null);
        if (existing == null) return ResponseEntity.status(404).build();
        existing.setName(req.getName());
        existing.setPhone(req.getPhone());
        existing.setDob(req.getDob());
        User saved = userService.updateProfile(existing.getId(), existing);
        UserProfileResponse resp = new UserProfileResponse();
        resp.setId(saved.getId());
        resp.setName(saved.getName());
        resp.setEmail(saved.getEmail());
        resp.setPhone(saved.getPhone());
        resp.setDob(saved.getDob());
        return ResponseEntity.ok(resp);
    }
}
