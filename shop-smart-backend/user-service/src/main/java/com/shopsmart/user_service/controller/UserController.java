package com.shopsmart.user_service.controller;

import com.shopsmart.user_service.dto.LoginRequest;
import com.shopsmart.user_service.model.User;
import com.shopsmart.user_service.service.UserService;
import com.shopsmart.user_service.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:5173") // 🔥 ADD THIS

public class UserController {

    private final UserService service;
    private final JwtUtil jwtUtil;

    public UserController(UserService service, JwtUtil jwtUtil) {
        this.service = service;
        this.jwtUtil = jwtUtil;
    }

    // ✅ REGISTER
    @PostMapping("/register")
    public Map<String, String> register(@Valid @RequestBody User user){
        service.register(user);

        Map<String, String> response = new HashMap<>();
        response.put("message", "User registered successfully");
        return response;
    }

    // ✅ GET ALL
    @GetMapping
    public List<User> getAll(){
        return service.getAll();
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public User getById(@PathVariable Long id){
        return service.getById(id);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public Map<String, String> update(@PathVariable Long id,
                                      @RequestBody User user){

        service.update(id, user);

        Map<String, String> response = new HashMap<>();
        response.put("message", "User updated successfully");
        return response;
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id){

        service.delete(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "User deleted successfully");
        return response;
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody LoginRequest request){

        User user = service.login(request.getEmail(), request.getPassword());

        // 🔥 FINAL FIX
        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("message", "Login successful");

        return response;
    }
}