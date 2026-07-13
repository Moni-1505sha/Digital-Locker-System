// package com.examly.springapp.repository;

// import java.util.List;

// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

// import com.examly.springapp.model.Document;

// @Repository
// public interface DocumentRepository extends JpaRepository<Document, Long> {

//     List<Document> findByOwnerId(Long ownerId);

// }

package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Document;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {

}