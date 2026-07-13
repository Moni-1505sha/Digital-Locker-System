// package com.examly.springapp.controller;

// import java.io.IOException;
// import java.util.List;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import com.examly.springapp.dto.DocumentDto;
// import com.examly.springapp.service.DocumentService;

// import lombok.RequiredArgsConstructor;


// @RestController
// @RequestMapping("/api/documents")
// @CrossOrigin(origins = "*")
// @RequiredArgsConstructor
// public class DocumentController {

//     private final DocumentService documentService;

//     @PostMapping(value = "/upload/{ownerId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//     public ResponseEntity<DocumentDto> uploadDocument(@RequestParam("file") MultipartFile file,@PathVariable Long ownerId) throws IOException {
//         return new ResponseEntity<>(documentService.uploadDocument(file, ownerId),HttpStatus.CREATED);
//     }

//     @GetMapping("/owner/{ownerId}")
//     public ResponseEntity<List<DocumentDto>> getDocumentsByOwner(@PathVariable Long ownerId) {
//         return ResponseEntity.ok(documentService.getDocumentsByOwner(ownerId));
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<DocumentDto> getDocumentById(@PathVariable Long id) {

//         return ResponseEntity.ok(documentService.getDocumentById(id));

//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<DocumentDto> updateDocument(@PathVariable Long id,@RequestBody DocumentDto documentDto) {
//         return ResponseEntity.ok(documentService.updateDocument(id, documentDto));
//     }

//     @DeleteMapping("/{id}")
//     public ResponseEntity<String> deleteDocument(@PathVariable Long id) {
//         documentService.deleteDocument(id);
//         return ResponseEntity.ok("Document deleted successfully");
//     }
// }

package com.examly.springapp.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Document;
import com.examly.springapp.service.DocumentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DocumentController {

    private final DocumentService documentService;

    @PostMapping
    public ResponseEntity<Document> saveDocument(
            @RequestParam String filename,
            @RequestParam(required = false) String email,
            @RequestBody(required = false) byte[] fileData) {

        Document document = documentService.saveDocument(filename, email, fileData);

        return new ResponseEntity<>(document, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Document> getDocument(@PathVariable Long id) {

        Optional<Document> document = documentService.getDocument(id);

        return document.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/metadata")
    public ResponseEntity<List<Map<String, Object>>> getAllMetadata() {

        return ResponseEntity.ok(documentService.getAllMetadata());
    }
}