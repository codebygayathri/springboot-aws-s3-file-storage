# Cloud file storage service using AWS S3

## Overview:

  Cloud File Storage Service is a Spring Boot REST API that allows users to upload, download, list, and delete files using Amazon S3. The application stores the actual files in AWS S3 while saving file metadata in PostgreSQL.

## Features

- Create, update, retrieve, and delete users
- Upload files to AWS S3
- Download files from AWS S3
- Delete files from AWS S3
- Store file metadata in PostgreSQL
- Retrieve all files for a specific user
- Retrieve file metadata by file ID
  
## Technologies and tools used

- Java 25
- Spring Boot
- Spring Data JPA
- PostgreSQL
- AWS S3
- Maven
- IntelliJ IDEA
- Postman

## Architecture

           Client
             │
             ▼
      Spring Boot REST API
             |
       ┌────────────┐
       ▼              ▼
      AWS S3     PostgreSQL
      (Files)    (Metadata)


## API Endpoints

| Method | Endpoint                   | Description       |
| ------ | -------------------------- | ----------------- |
| POST   | /users                     | Create User       |
| GET    | /users                     | Get All Users     |
| GET    | /users/{id}                | Get User          |
| PUT    | /users/{id}                | Update User       |
| DELETE | /users/{id}                | Delete User       |
| POST   | /files/upload              | Upload File       |
| GET    | /files/user/{userId}       | Get User Files    |
| GET    | /files/{fileId}            | Get File Metadata |
| GET    | /files/download/{fileId}   | Download File     |
| DELETE | /files/{fileId}            | Delete File       |

## Database

Tables:
  - users
  - files

Relationship:
  One User → Multiple Files
  <img width="446" height="447" alt="important11" src="https://github.com/user-attachments/assets/18cc530c-8993-4064-9e61-6b297f25fe30" />
  <img width="1038" height="351" alt="important12" src="https://github.com/user-attachments/assets/18d466d9-38e3-478a-9693-d99aee3af0be" />
  <img width="1039" height="377" alt="important13" src="https://github.com/user-attachments/assets/0dd66dc0-3ccf-4377-8d09-8cf1192c2973" />

## Project structure

    src
     ├── controller
     ├── service
     ├── repo
     ├── model
     ├── config
     └── resources

## Screenshots

### AWS S3 Bucket 
<img width="1279" height="668" alt="important14" src="https://github.com/user-attachments/assets/3d40ee62-7c6f-4a37-a395-9236e7dd64ea" />

### Upload a file 
<img width="1280" height="522" alt="important15" src="https://github.com/user-attachments/assets/b7e0f0e2-b5f0-4ce5-8e43-3cda7ac43a18" />

### Metadata added to Postgres DB
<img width="1038" height="425" alt="important16" src="https://github.com/user-attachments/assets/bd1ac71e-dcdc-44ff-a0a0-3c26f934ec28" />
<img width="1046" height="381" alt="important17" src="https://github.com/user-attachments/assets/277fb6b6-c2cf-485f-8263-394f26e0256a" />

### Get file metadata for a specific user
<img width="1260" height="547" alt="important18" src="https://github.com/user-attachments/assets/352f63fe-ccc9-4d9f-a6c2-e2f9efd3c93f" />

### Download a file 
<img width="1280" height="671" alt="important19" src="https://github.com/user-attachments/assets/56bfe520-1f31-4c5b-9990-e64eca23fa5b" />

### Delete a file 
<img width="1280" height="526" alt="important20" src="https://github.com/user-attachments/assets/9dc058c8-0e16-4508-9879-e47d25f9c470" />

### File metadata removed from Postgres 
<img width="1040" height="410" alt="important21" src="https://github.com/user-attachments/assets/4508d1b0-38db-4440-a572-5310f83aac96" />

### File removed from S3 bucket
<img width="1272" height="668" alt="important22" src="https://github.com/user-attachments/assets/9dfcc9ca-9a84-4f2f-9f8f-b64e2fba4047" />

## Design Principle
### Separation of concerns
  The application follows a clean architecture by storing structured file metadata (such as file name, size, content type, upload time, and user information) in PostgreSQL, while storing the actual file contents in Amazon S3. This separation improves scalability, maintainability, and storage efficiency.

## Future Enhancements

  - Implement Spring Security with JWT authentication.
  - Generate pre-signed Amazon S3 URLs for secure file access.
  - Add pagination and search for file management.
  - Support file versioning and sharing.












