package com.example.FileStorageService.repo;

import com.example.FileStorageService.model.StoredFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StoredFileRepo extends JpaRepository<StoredFile,Integer> {

    List<StoredFile> findByUserId(int userId);

}
