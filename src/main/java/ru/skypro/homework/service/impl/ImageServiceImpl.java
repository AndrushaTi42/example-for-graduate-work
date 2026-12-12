package ru.skypro.homework.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.service.ImageService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Slf4j
@Service
public class ImageServiceImpl implements ImageService {

    @Value("${path.to.images}")
    private String imagesDir;

    @Override
    public String saveImage(MultipartFile image) throws IOException {
        Path uploadPath = Paths.get(imagesDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String originalFilename = image.getOriginalFilename();
        String extension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        String newFilename = UUID.randomUUID() + extension;

        Path filePath = uploadPath.resolve(newFilename);
        Files.copy(image.getInputStream(), filePath);

        log.info("Файл успешно сохранен на диск: {}", newFilename);
        return newFilename;
    }

    @Override
    public byte[] getImage(String filename) throws IOException {
        Path filePath = Paths.get(imagesDir).resolve(filename);
        return Files.readAllBytes(filePath);
    }
}
