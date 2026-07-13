// package com.examly.springapp.service.impl;

// import java.io.IOException;
// import java.time.LocalDateTime;
// import java.util.List;
// import java.util.stream.Collectors;

// import org.springframework.stereotype.Service;
// import org.springframework.web.multipart.MultipartFile;

// import com.examly.springapp.dto.DocumentDto;
// import com.examly.springapp.model.Document;
// import com.examly.springapp.model.User;
// import com.examly.springapp.repository.DocumentRepository;
// import com.examly.springapp.repository.UserRepository;
// import com.examly.springapp.service.DocumentService;

// import lombok.RequiredArgsConstructor;

// @Service
// @RequiredArgsConstructor
// public class DocumentServiceImpl implements DocumentService {


//     private final DocumentRepository documentRepository;

//     private final UserRepository userRepository;



//     @Override
//     public DocumentDto uploadDocument(MultipartFile file, Long ownerId) throws IOException {


//         User owner = userRepository.findById(ownerId)
//                 .orElseThrow(() -> new RuntimeException("Owner not found"));


//         Document document = new Document();

//         document.setName(file.getOriginalFilename());

//         document.setFileType(file.getContentType());

//         /*
//          * Here you can replace with AWS S3 / cloud storage URL
//          * For now storing file name as URL
//          */
//         document.setFileUrl(file.getOriginalFilename());

//         document.setSize(file.getSize());

//         document.setUploadedAt(LocalDateTime.now());

//         document.setOwner(owner);


//         Document savedDocument = documentRepository.save(document);


//         return convertToDto(savedDocument);
//     }




//     @Override
//     public List<DocumentDto> getDocumentsByOwner(Long ownerId) {


//         return documentRepository.findByOwnerId(ownerId)
//                 .stream()
//                 .map(this::convertToDto)
//                 .collect(Collectors.toList());

//     }




//     @Override
//     public DocumentDto getDocumentById(Long id) {


//         Document document = documentRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Document not found"));


//         return convertToDto(document);

//     }





//     @Override
//     public DocumentDto updateDocument(Long id, DocumentDto documentDto) {


//         Document document = documentRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Document not found"));



//         document.setName(documentDto.getName());

//         document.setFileType(documentDto.getFileType());

//         document.setFileUrl(documentDto.getFileUrl());

//         document.setSize(documentDto.getSize());


//         Document updatedDocument = documentRepository.save(document);


//         return convertToDto(updatedDocument);

//     }





//     @Override
//     public void deleteDocument(Long id) {


//         Document document = documentRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Document not found"));


//         documentRepository.delete(document);

//     }





//     private DocumentDto convertToDto(Document document) {


//         DocumentDto dto = new DocumentDto();


//         dto.setId(document.getId());

//         dto.setName(document.getName());

//         dto.setFileType(document.getFileType());

//         dto.setFileUrl(document.getFileUrl());

//         dto.setSize(document.getSize());


//         return dto;

//     }

// }

package com.examly.springapp.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Document;
import com.examly.springapp.repository.DocumentRepository;
import com.examly.springapp.service.DocumentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;

    @Override
    public Document saveDocument(String filename, String email, byte[] fileData) {

        Document document = new Document();

        document.setFilename(filename);
        document.setEmail(email);
        document.setFileData(fileData);

        return documentRepository.save(document);
    }

    @Override
    public Optional<Document> getDocument(Long id) {
        return documentRepository.findById(id);
    }

    @Override
    public List<Map<String, Object>> getAllMetadata() {

        List<Document> documents = documentRepository.findAll();
        List<Map<String, Object>> metadataList = new ArrayList<>();

        for (Document document : documents) {

            Map<String, Object> metadata = new HashMap<>();

            metadata.put("id", document.getId());
            metadata.put("filename", document.getFilename());
            metadata.put("email", document.getEmail());

            metadataList.add(metadata);
        }

        return metadataList;
    }
}