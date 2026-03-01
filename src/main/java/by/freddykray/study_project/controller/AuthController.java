package by.freddykray.study_project.controller;

import by.freddykray.study_project.dto.AuthResponse;
import by.freddykray.study_project.dto.LoginRequest;
import by.freddykray.study_project.dto.RegisterRequest;
import by.freddykray.study_project.service.AuthService;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private AuthService service;

    @PostMapping("/registration")
    public ResponseEntity<AuthResponse> registr(@RequestBody RegisterRequest record) {
        service.register(record);
        return ResponseEntity.ok(new AuthResponse("ok"));
    }

    @PostMapping("/login")
    public ResponseEntity<Void> login(@RequestBody LoginRequest record,
                                      HttpSession session) {
        service.authenticate(record);
        session.setAttribute("username", record.username());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/me")
    public ResponseEntity<String> me(HttpSession session) {
        Object name = session.getAttribute("username");

        if (name == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return ResponseEntity.ok(name.toString());
    }
}
