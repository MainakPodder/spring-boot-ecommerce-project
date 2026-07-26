package com.ecommerce.project.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {

    @Override
    public String uploadImage(String path, MultipartFile file)  throws IOException{
        // i. Get original filename.
        String originalFileName = file.getOriginalFilename();

        // ii. Generate unique filename using UUID.randomUUID().
        String randomID = UUID.randomUUID().toString();

        // skybag.jpg -> 1234 -> 1234.jpg
        String extension = originalFileName.substring(originalFileName.lastIndexOf('.'));
        String fileName = randomID.concat(extension);
        String filePath = path + File.separator + fileName;

        // iii. Preserve original extension (.jpg, .png, etc.).
        File folder = new File(path);

        // iv. Ensure directory exists (mkdir() if not).
        if (!folder.exists()) folder.mkdir();

        // v. Copy file using Files.copy(image.getInputStream(), Paths.get(filePath)).
        Files.copy(file.getInputStream(), Paths.get(filePath));

        return  fileName;
    }
}
