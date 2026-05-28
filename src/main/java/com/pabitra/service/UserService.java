package com.pabitra.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pabitra.entity.User;
import com.pabitra.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

//    @Autowired
//    private PasswordEncoder encoder;

    // ✅ Register User
    public void registerUser(User user) {
        user.setPassword((user.getPassword())); // encrypt password
        repo.save(user);
    }

    // ✅ Get All Users
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // ✅ Find User by Username
    public User findByUsername(String username) {
        return repo.findByUsername(username);
    }

    // ✅ Delete User
    public void deleteUser(Long id) {
        repo.deleteById(id);
    }
}
