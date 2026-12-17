package com.azaan.hamaralabs.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.azaan.hamaralabs.dto.LoginRequest;
import com.azaan.hamaralabs.dto.LoginResponse;
import com.azaan.hamaralabs.entity.User;
import com.azaan.hamaralabs.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public LoginResponse login(LoginRequest request, HttpSession session) {

        Optional<User> optionalUser =
                userRepository.findByEmail(request.getEmail());

        if (optionalUser.isEmpty()) {
            return new LoginResponse(
                    null,
                    null,
                    null,
                    "Email not found"
            );
        }

        User user = optionalUser.get();

        boolean passwordMatches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword());

        if (!passwordMatches) {
            return new LoginResponse(
                    null,
                    null,
                    null,
                    "Incorrect password"
            );
        }

        session.setAttribute("userId", user.getId());
        session.setAttribute("userName", user.getName());
        session.setAttribute("userRole", user.getRole());

        return new LoginResponse(
                user.getId(),
                user.getName(),
                user.getRole(),
                "Login Successful"
        );
    }

    @Override
    public void logout(HttpSession session) {

        session.invalidate();

    }

    

}