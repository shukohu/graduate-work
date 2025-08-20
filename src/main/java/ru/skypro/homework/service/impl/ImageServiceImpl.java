package ru.skypro.homework.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.service.ImageService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class ImageServiceImpl implements ImageService {

    @Value("${images.dir}")
    private String imagesDir;

    @Override
    public String saveImage(MultipartFile file) throws IOException{
        String ext = getExt(file.getOriginalFilename());
        String name = UUID.randomUUID() + (ext.isBlank() ? "" : "." + ext);
        Path path = Path.of(imagesDir, name);
        Files.createDirectories(path.getParent());
        file.transferTo(path);
        return name;
    }
    @Override
    public  byte[] getImage(String fileName) throws IOException {
        return Files.readAllBytes(Path.of(imagesDir, fileName));
    }
    @Override
    public void deleteImage(String fileName) throws IOException{
        Files.deleteIfExists(Path.of(imagesDir, fileName));
    }

    private String getExt(String fn) {
        if (fn == null || !fn.contains("."))return "";
        return fn.substring(fn.lastIndexOf('.') + 1);
    }
}
