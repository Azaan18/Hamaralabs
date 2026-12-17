package com.azaan.hamaralabs.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.azaan.hamaralabs.dto.UserResponse;
import com.azaan.hamaralabs.entity.Role;
import com.azaan.hamaralabs.entity.User;
import com.azaan.hamaralabs.service.UserService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // anyone who registers is a student, admins are created separately
    @PostMapping("/register")
    public UserResponse registerUser(@RequestBody User user) {
        user.setRole(Role.STUDENT);
        User saved = userService.registerUser(user);
        return convert(saved);
    }

    // the user who is logged in right now
    @GetMapping("/me")
    public UserResponse me(HttpSession session) {
        Object id = session.getAttribute("userId");
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Not logged in");
        }
        User user = userService.getUserById((Long) id);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Not logged in");
        }
        return convert(user);
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        return convert(user);
    }

    @GetMapping
    public List<UserResponse> getAllUsers() {
        List<UserResponse> result = new ArrayList<>();
        for (User user : userService.getAllUsers()) {
            result.add(convert(user));
        }
        return result;
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable Long id, @RequestBody User user) {
        User updated = userService.updateUser(id, user);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        return convert(updated);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User Deleted Successfully";
    }

    // we never send the password hash back
    private UserResponse convert(User u) {
        return new UserResponse(u.getId(), u.getName(), u.getRollNo(),
                u.getSchool(), u.getEmail(), u.getRole());
    }
}
