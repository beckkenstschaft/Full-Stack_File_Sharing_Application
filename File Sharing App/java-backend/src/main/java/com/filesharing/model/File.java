package com.filesharing.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class File {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String filename;
    private String originalname;
    private String mimetype;
    private Long size;
    private String path;
    private Date uploadedAt = new Date();

    // Getters and Setters
}
