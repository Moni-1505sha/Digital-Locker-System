package com.examly.springapp.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.examly.springapp.model.Document;
import com.examly.springapp.service.DocumentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/documents")
@CrossOrigin(origins="*")
public class DocumentController {
    
    private final DocumentService service;

    @PostMapping("/upload")
    public ResponseEntity<Document> upload(@RequestParam MultipartFile file,@RequestParam String email) throws IOException{
        return ResponseEntity.ok(service.upload(file,email));
    }

    @GetMapping("/list")
    public ResponseEntity<List<Document>> getDocuments(){
        return ResponseEntity.ok(service.getAllDocuments());
    }
}
