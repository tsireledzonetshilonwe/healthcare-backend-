package za.ac.cput.healthcarebackend.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.healthcarebackend.dto.LoginRequest;
import za.ac.cput.healthcarebackend.dto.SignupRequest;
import za.ac.cput.healthcarebackend.dto.UserProfileResponse;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.service.UserService;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request) {
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password("")
                .phone(request.getPhone())
                .dob(request.getDob())
                .build();
        try {
            userService.register(user, request.getPassword());
            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request, HttpServletRequest httpRequest) {
        return userService.findByEmail(request.getEmail())
                .filter(user -> userService.checkPassword(user, request.getPassword()))
                .map(user -> {
                    HttpSession session = httpRequest.getSession(true);
                    session.setAttribute("userId", user.getId());
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.status(401).body("Invalid credentials"));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return ResponseEntity.ok().build();
    }
}
