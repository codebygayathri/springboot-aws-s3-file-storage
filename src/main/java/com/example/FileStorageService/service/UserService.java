package com.example.FileStorageService.service;

import com.example.FileStorageService.model.StoredFile;
import com.example.FileStorageService.model.User;
import com.example.FileStorageService.repo.StoredFileRepo;
import com.example.FileStorageService.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {


    @Autowired
    private UserRepo userRepo;

    public User saveUser(User user){
        return userRepo.save(user);
    }

    public List<User> getAllUsers(){
        return userRepo.findAll();
    }

    public User getUserById(int id){
        return userRepo.findById(id).orElse(null);
    }

    public User updateUserById(int id, User updatedUser){
        User existingUser = userRepo.findById(id).orElse(null);
        if(existingUser == null){
            return null;
        }
        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        return userRepo.save(existingUser);
    }

    public void deleteUser(int id){
        userRepo.deleteById(id);
    }
}
