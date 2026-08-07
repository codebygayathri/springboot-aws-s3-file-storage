package com.example.FileStorageService.repo;

import com.example.FileStorageService.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {

}
