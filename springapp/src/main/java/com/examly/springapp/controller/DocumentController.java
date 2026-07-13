package com.examly.springapp.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.examly.springapp.model.Document;
import com.examly.springapp.service.DocumentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin("*")
@Tag(name = "Document Controller", description = "APIs for managing documents")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @Operation(summary = "Save document")
    @PostMapping("/save")
    public Document saveDocument(@RequestParam String filename,
                                 @RequestParam String email,
                                 @RequestParam MultipartFile file) throws Exception {

        return documentService.saveDocument(
                filename,
                email,
                file.getBytes());
    }

    @Operation(summary = "Get document by ID")
    @GetMapping("/{id}")
    public Optional<Document> getDocument(@PathVariable Long id) {

        return documentService.getDocument(id);
    }

    @Operation(summary = "Get all document metadata")
    @GetMapping("/metadata")
    public List<Map<String, Object>> getMetadata() {

        return documentService.getAllMetadata();
    }

    @Operation(summary = "Upload document")
    @PostMapping("/upload")
    public Document upload(@RequestParam MultipartFile file,
                           @RequestParam String email) {

        return documentService.uploadDocument(file, email);
    }

    @Operation(summary = "Get all documents")
    @GetMapping
    public List<Document> getAllDocuments() {

        return documentService.getAllDocuments();
    }

    @Operation(summary = "Update document")
    @PutMapping("/{id}")
    public Document updateDocument(@PathVariable Long id,
                                   @RequestBody Document document) {

        return documentService.updateDocument(id, document);
    }

    @Operation(summary = "Delete document")
    @DeleteMapping("/{id}")
    public String deleteDocument(@PathVariable Long id) {

        documentService.deleteDocument(id);
        return "Document Deleted Successfully";
    }
}