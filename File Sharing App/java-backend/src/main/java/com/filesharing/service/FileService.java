package com.filesharing.service;

import com.filesharing.model.File;
import com.filesharing.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FileService {
    @Autowired
    private FileRepository repository;

    public List<File> getAllFiles() {
        return repository.findAll();
    }

    public File save(File file) {
        return repository.save(file);
    }

    public File getFile(Long id) {
        return repository.findById(id).orElse(null);
    }
}
