package com.example.FileStorageService.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "files")
public class StoredFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;
        private String fileName;
        private String contentType;
        private long  fileSize;
        private String s3Key;
        private LocalDateTime uploadTime;
        @ManyToOne
        @JoinColumn(name = "user_id")
        @JsonBackReference
        private User user;
}
