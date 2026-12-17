package com.azaan.hamaralabs.service;

import com.azaan.hamaralabs.dto.LoginRequest;
import com.azaan.hamaralabs.dto.LoginResponse;

import jakarta.servlet.http.HttpSession;

public interface AuthService {

    LoginResponse login(LoginRequest request,HttpSession session);

     void logout(HttpSession session);

}