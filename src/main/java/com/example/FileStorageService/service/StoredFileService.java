package com.example.FileStorageService.service;

import com.example.FileStorageService.model.StoredFile;
import com.example.FileStorageService.model.User;
import com.example.FileStorageService.repo.StoredFileRepo;
import com.example.FileStorageService.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StoredFileService {


    @Autowired
    private StoredFileRepo storedFileRepo;
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private S3Service s3Service;



    public String uploadFile(MultipartFile file, int userId) throws IOException {
        String s3Key = s3Service.uploadFile(file);
        User user = userRepo.findById(userId).orElse(null);

        StoredFile storedFile = new StoredFile();

        storedFile.setFileName(file.getOriginalFilename());
        storedFile.setContentType(file.getContentType());
        storedFile.setFileSize(file.getSize());
        storedFile.setUploadTime(LocalDateTime.now());
        storedFile.setS3Key(s3Key);
        storedFile.setUser(user);
        storedFileRepo.save(storedFile);
        return "File uploaded successfully";

    }


    public byte[] downloadFile(int fileId) {



        StoredFile storedFile = storedFileRepo.findById(fileId).orElse(null);

        if (storedFile == null) {
            System.out.println("2. File not found");
            return null;
        }

        System.out.println("3. S3 Key = " + storedFile.getS3Key());

        byte[] data = s3Service.downloadFile(storedFile.getS3Key());

        return data;
    }
    public List<StoredFile> getFileByUserId(int id){
        return storedFileRepo.findByUserId(id);
    }

    public StoredFile getFileById(int id){
        return storedFileRepo.findById(id).orElse(null);
    }

    public String deleteFile(int id) {

        StoredFile file = getFileById(id);

        if (file == null) {
            return "File not found";
        }
        System.out.println("Deleting from S3: " + file.getS3Key());



        // Delete from S3
        s3Service.deleteFile(file.getS3Key());

        // Delete from PostgreSQL
        storedFileRepo.delete(file);

        return "File deleted successfully";
    }


}
