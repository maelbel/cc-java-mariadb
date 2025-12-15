package com.dawan.medical_api.service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;

/**
 * Service for storing and retrieving files.
 */
@Service
public class FileStorageService {

    private final Path root = Path.of("uploads");

    /**
     * Initializes the file storage service by creating the root directory.
     * @throws IOException if an I/O error occurs when creating the directory.
     */
    public FileStorageService() throws IOException {
        Files.createDirectories(root);
    }

    /**
     * Loads a file as a resource from the storage.
     * @param relativePath The relative path of the file to load.
     * @return The resource if it exists and is readable, otherwise null.
     * @throws MalformedURLException if the path is not a valid URL.
     */
    public java.util.Optional<Resource> loadAsResource(String relativePath) throws MalformedURLException {
        Path p = root.resolve(relativePath);
        Resource res = new UrlResource(p.toUri());
        if (res.exists() && res.isReadable()) return java.util.Optional.of(res);
        return java.util.Optional.empty();
    }
}
