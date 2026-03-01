package by.freddykray.study_project.service;

import by.freddykray.study_project.dto.AuthResponse;
import by.freddykray.study_project.dto.LoginRequest;
import by.freddykray.study_project.dto.RegisterRequest;
import by.freddykray.study_project.exception.UnauthorizedException;
import by.freddykray.study_project.exception.UserNotFoundException;
import by.freddykray.study_project.inmemory.InMemoryUserStore;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@AllArgsConstructor
public class AuthService {

    private final InMemoryUserStore inMemoryUserStore;

    public void register(RegisterRequest request) {
        if (!StringUtils.hasText(request.username())) throw new IllegalArgumentException("username is blank");
        if (!StringUtils.hasText(request.password())) throw new IllegalArgumentException("password is blank");

        // MVP: passwordHash = password (потом заменим на BCrypt)
        inMemoryUserStore.create(request.username().trim(), request.password());
    }

        public void authenticate(LoginRequest record) {
        var user = inMemoryUserStore.getOrNull(record.username());

        if (user == null) {
            throw new UserNotFoundException(record.username()); // 404
        }

        if (!user.passwordHash().equals(record.password())) {
            throw new UnauthorizedException(); // 401
        }
    }

}
