package com.example.FileStorageService.controller;

import com.example.FileStorageService.model.StoredFile;
import com.example.FileStorageService.service.StoredFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import java.io.IOException;
import java.util.List;


@RestController
@RequestMapping("/files")
public class StoredFileController {

    @Autowired
    private StoredFileService storedFileService;


    @PostMapping("/upload")
    public String uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("userId") int userId) throws IOException {

        return storedFileService.uploadFile(file, userId);
    }
    @GetMapping("/download/{fileId}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable int fileId) {

        StoredFile storedFile = storedFileService.getFileById(fileId);

        if (storedFile == null) {
            return ResponseEntity.notFound().build();
        }

        byte[] fileData = storedFileService.downloadFile(fileId);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + storedFile.getFileName() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(fileData);
    }

    @GetMapping("user/{userId}")
    public List<StoredFile> getFilesByUserId(@PathVariable int userId){
        return storedFileService.getFileByUserId(userId);
    }

    @GetMapping("/{fileId}")
    public StoredFile getFileById(@PathVariable int fileId){
        return storedFileService.getFileById(fileId);
    }

    @DeleteMapping("/{fileId}")
    public String deleteFile(@PathVariable int fileId) {
        return storedFileService.deleteFile(fileId);
    }


}
