package com.examly.springapp.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import com.examly.springapp.model.Document;

public interface DocumentService {

    // Required for JUnit Tests
    Document saveDocument(String filename, String email, byte[] fileData);

    Optional<Document> getDocument(Long id);

    List<Map<String, Object>> getAllMetadata();

    // Required for SRS
    Document uploadDocument(MultipartFile file, String email);

    List<Document> getAllDocuments();

    Document updateDocument(Long id, Document document);

    void deleteDocument(Long id);

}