package com.filesharing.controller;

import com.filesharing.model.File;
import com.filesharing.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/files")
public class FileController {

    @Autowired
    private FileService service;

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile multipart) throws IOException {
        String path = "uploads/" + System.currentTimeMillis() + "-" + multipart.getOriginalFilename();
        try (FileOutputStream fos = new FileOutputStream(path)) {
            fos.write(multipart.getBytes());
        }

        File file = new File();
        file.setFilename(path);
        file.setOriginalname(multipart.getOriginalFilename());
        file.setMimetype(multipart.getContentType());
        file.setSize(multipart.getSize());
        file.setPath(path);
        return ResponseEntity.ok(service.save(file));
    }

    @GetMapping
    public List<File> list() {
        return service.getAllFiles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        File file = service.getFile(id);
        if (file == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(file);
    }
}
