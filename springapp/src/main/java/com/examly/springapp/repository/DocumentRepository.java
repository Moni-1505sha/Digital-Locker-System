package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examly.springapp.model.Document;
import com.examly.springapp.model.User;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    List<Document> findByOwner(User owner);

    List<Document> findByArchivedFalse();

    List<Document> findByFilenameContainingIgnoreCase(String filename);

}