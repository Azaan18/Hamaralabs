package com.azaan.hamaralabs.config;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.azaan.hamaralabs.entity.Role;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// Checks every API call: you must be logged in (401), and students can
// only use a few endpoints (403). Admins can use everything.
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {
        String method = request.getMethod();
        String path = request.getRequestURI();

        if (method.equals("OPTIONS") || isPublic(method, path)) {
            return true;
        }

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null || session.getAttribute("userRole") == null) {
            return sendError(response, 401, "Please log in");
        }

        Long userId = (Long) session.getAttribute("userId");
        Object role = session.getAttribute("userRole");

        if (role == Role.ADMIN) {
            return true;
        }
        if (role == Role.STUDENT && studentCanAccess(method, path, userId)) {
            return true;
        }
        return sendError(response, 403, "You are not allowed to do this");
    }

    // these three don't need a login
    private boolean isPublic(String method, String path) {
        if (!method.equals("POST")) {
            return false;
        }
        return path.equals("/auth/login") || path.equals("/auth/logout") || path.equals("/users/register");
    }

    private boolean studentCanAccess(String method, String path, Long userId) {
        // so /activities/ and /activities are treated the same
        if (path.length() > 1 && path.endsWith("/")) {
            path = path.substring(0, path.length() - 1);
        }
        String[] parts = path.split("/"); // "/users/5" gives ["", "users", "5"]

        if (method.equals("POST")) {
            // students can only submit work (SubmissionController checks it is their own)
            return path.equals("/submissions") || path.equals("/submissions/upload");
        }
        if (!method.equals("GET")) {
            return false;
        }

        if (path.equals("/users/me")) {
            return true;
        }

        // reading activities is fine
        if (parts.length == 2 && parts[1].equals("activities")) {
            return true;
        }
        if (parts.length == 3 && parts[1].equals("activities") && isNumber(parts[2])) {
            return true;
        }

        // their own profile only
        if (parts.length == 3 && parts[1].equals("users") && isNumber(parts[2])) {
            return Long.parseLong(parts[2]) == userId;
        }

        // downloading a submission file (the controller checks the file is theirs)
        if (parts.length == 4 && parts[1].equals("submissions") && isNumber(parts[2]) && parts[3].equals("file")) {
            return true;
        }

        // their own assignments and submissions only
        if (parts.length == 4 && parts[2].equals("student") && isNumber(parts[3])) {
            if (parts[1].equals("assigned-activities") || parts[1].equals("submissions")) {
                return Long.parseLong(parts[3]) == userId;
            }
        }

        return false;
    }

    private boolean isNumber(String text) {
        return text.matches("\\d{1,18}");
    }

    private boolean sendError(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"message\":\"" + message + "\"}");
        return false;
    }
}
