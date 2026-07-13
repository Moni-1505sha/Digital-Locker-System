// package com.examly.springapp.service;

// import java.io.IOException;
// import java.util.List;

// import org.springframework.web.multipart.MultipartFile;

// import com.examly.springapp.dto.DocumentDto;

// public interface DocumentService {

//     DocumentDto uploadDocument(MultipartFile file, Long ownerId) throws IOException;

//     List<DocumentDto> getDocumentsByOwner(Long ownerId);

//     DocumentDto getDocumentById(Long id);

//     DocumentDto updateDocument(Long id, DocumentDto documentDto);

//     void deleteDocument(Long id);

// }
package com.examly.springapp.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.examly.springapp.model.Document;

public interface DocumentService {

    Document saveDocument(String filename, String email, byte[] fileData);

    Optional<Document> getDocument(Long id);

    List<Map<String, Object>> getAllMetadata();

}