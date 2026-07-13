package com.examly.springapp.model;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "folders")
public class Folder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    @ManyToOne
    @JoinColumn(name = "parent_folder_id")
    private Folder parentFolder;

    @OneToMany(mappedBy = "parentFolder")
    private List<Folder> subFolders;

    @OneToMany(mappedBy = "folder")
    private List<Document> documents;

}

// package com.examly.springapp.model;

// import java.time.LocalDateTime;

// import javax.persistence.Entity;
// import javax.persistence.GeneratedValue;
// import javax.persistence.GenerationType;
// import javax.persistence.Id;
// import javax.persistence.JoinColumn;
// import javax.persistence.ManyToOne;

// import lombok.Getter;
// import lombok.Setter;

// @Entity
// @Getter
// @Setter
// public class Folder {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private String name;

//     private LocalDateTime createdAt;

//     @ManyToOne
//     @JoinColumn(name = "owner_id")
//     private User owner;

//     @ManyToOne
//     @JoinColumn(name = "parent_folder_id")
//     private Folder parentFolder;

// }