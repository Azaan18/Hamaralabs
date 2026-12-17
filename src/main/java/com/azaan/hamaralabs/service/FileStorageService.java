package com.azaan.hamaralabs.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

// saves uploaded files in a folder on the server (default: ./uploads)
@Service
public class FileStorageService {

    private final Path folder;

    public FileStorageService(@Value("${app.upload-dir:uploads}") String uploadDir) throws IOException {
        this.folder = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(folder);
    }

    // returns the name the file was stored under (a random name, so nothing can overwrite anything)
    public String save(MultipartFile file) {
        String extension = "";
        String original = file.getOriginalFilename();
        if (original != null) {
            int dot = original.lastIndexOf('.');
            if (dot >= 0) {
                String ext = original.substring(dot).toLowerCase();
                if (ext.matches("\\.[a-z0-9]{1,10}")) {
                    extension = ext;
                }
            }
        }

        String storedName = UUID.randomUUID() + extension;
        try {
            Files.copy(file.getInputStream(), folder.resolve(storedName), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Could not save the file, please try again");
        }
        return storedName;
    }

    // returns null if the file isn't there
    public Resource load(String storedName) {
        Path path = folder.resolve(storedName).normalize();
        if (!path.startsWith(folder) || !Files.exists(path)) {
            return null;
        }
        return new FileSystemResource(path);
    }
}
