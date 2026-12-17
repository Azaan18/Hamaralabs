package com.azaan.hamaralabs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.azaan.hamaralabs.dto.LoginRequest;
import com.azaan.hamaralabs.dto.LoginResponse;
import com.azaan.hamaralabs.service.AuthService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request,
                               HttpSession session,
                               HttpServletRequest httpRequest) {

        LoginResponse response = authService.login(request, session);

        if (response.getId() != null) {
            // new session id after login
            httpRequest.changeSessionId();
        }

        return response;
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {

        authService.logout(session);

        return "Logout Successful";
    }

}