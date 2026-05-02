package com.shopsmart.user_service.service;

import com.shopsmart.user_service.model.User;
import com.shopsmart.user_service.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    // ✅ REGISTER
    public User register(User user){

        String email = user.getEmail().toLowerCase();

        if(repo.existsByEmailIgnoreCase(email)){
            throw new RuntimeException("Email already exists");
        }

        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return repo.save(user);
    }

    // ✅ GET ALL USERS
    public List<User> getAll(){
        return repo.findAll();
    }

    // ✅ GET USER BY ID
    public User getById(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✅ UPDATE USER
    public User update(Long id, User updatedUser){

        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail().toLowerCase());

        if(updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()){
            user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        }

        user.setRole(updatedUser.getRole());

        return repo.save(user);
    }

    // ✅ DELETE USER
    public void delete(Long id){

        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        repo.delete(user);
    }

    // ✅ LOGIN
    public User login(String email, String password){

        User user = repo.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(!passwordEncoder.matches(password, user.getPassword())){
            throw new RuntimeException("Invalid password");
        }

        return user;
    }
}