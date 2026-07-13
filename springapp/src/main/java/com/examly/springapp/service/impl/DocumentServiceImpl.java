package com.examly.springapp.service.impl;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.examly.springapp.exception.DocumentNotFoundException;
import com.examly.springapp.model.Document;
import com.examly.springapp.repository.DocumentRepository;
import com.examly.springapp.service.DocumentService;

@Service
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;

    public DocumentServiceImpl(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    // ==========================
    // JUnit Methods
    // ==========================

    @Override
    public Document saveDocument(String filename, String email, byte[] fileData) {

        Document document = new Document();

        document.setFilename(filename);
        document.setEmail(email);
        document.setFileData(fileData);

        // SRS fields
        document.setFileType(getExtension(filename));
        document.setSize(fileData == null ? 0L : (long) fileData.length);
        document.setUploadedAt(LocalDateTime.now());
        document.setArchived(false);
        document.setFileUrl("uploads/" + filename);

        return documentRepository.save(document);
    }

    @Override
    public Optional<Document> getDocument(Long id) {

        Document document = documentRepository.findById(id).orElseThrow(() ->
                    new DocumentNotFoundException("Document not found with id : " + id));

        return Optional.of(document);
    }

    @Override
    public List<Map<String, Object>> getAllMetadata() {

        List<Document> documents = documentRepository.findAll();

        List<Map<String, Object>> metadata = new ArrayList<>();

        for (Document document : documents) {

            Map<String, Object> map = new HashMap<>();

            map.put("id", document.getId());
            map.put("filename", document.getFilename());
            map.put("email", document.getEmail());

            metadata.add(map);
        }

        return metadata;
    }

    // ==========================
    // SRS Methods
    // ==========================

    @Override
    public Document uploadDocument(MultipartFile file, String email) {

        try {

            return saveDocument(
                    file.getOriginalFilename(),
                    email,
                    file.getBytes());

        } catch (IOException e) {
            throw new RuntimeException("File upload failed");
        }

    }

    @Override
    public List<Document> getAllDocuments() {

        return documentRepository.findAll();
    }

    @Override
    public Document updateDocument(Long id, Document document) {

        document.setId(id);

        return documentRepository.save(document);
    }

    @Override
    public void deleteDocument(Long id) {

        documentRepository.deleteById(id);
    }

    // ==========================
    // Helper Method
    // ==========================

    private String getExtension(String filename) {

        if (filename == null || !filename.contains(".")) {
            return "";
        }

        return filename.substring(filename.lastIndexOf(".") + 1);

    }

}