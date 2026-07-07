package com.examly.springapp.service;

import java.io.IOException;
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

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentService {
    
    private final DocumentRepository repo;

    public Document upload(MultipartFile file,String email) throws IOException{
        return saveDocument(file.getOriginalFilename(),email,file.getBytes());
    }

    public Document saveDocument(String filename,String email,byte[] fileData){
        Document document=new Document();
        document.setFilename(filename);
        document.setEmail(email);
        document.setFileData(fileData);
        return repo.save(document);
    }

    public List<Document> getAllDocuments(){
        return repo.findAll();
    }
    
    public Optional<Document> getDocument(Long id){
        return repo.findById(id);

    }

    public Document getDocumentById(Long id){
        return repo.findById(id).orElseThrow(DocumentNotFoundException::new);
    }

    public List<Map<String,Object>> getAllMetadata(){
        List<Map<String,Object>> list=new ArrayList<>();

        for(Document doc: repo.findAll()){
            Map<String,Object> map=new HashMap<>();

            map.put("id",doc.getId());
            map.put("filename",doc.getFilename());
            map.put("email",doc.getEmail());

            list.add(map);
        }
        return list;
    }
}
