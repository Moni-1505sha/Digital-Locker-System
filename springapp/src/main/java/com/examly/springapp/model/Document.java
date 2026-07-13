package com.examly.springapp.model;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "documents")
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ==========================
    // Required by JUnit Tests
    // ==========================

    private String filename;

    private String email;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] fileData;

    // ==========================
    // Required by SRS
    // ==========================

    private String fileType;

    private Long size;

    private String fileUrl;

    private Boolean archived = false;

    private LocalDateTime uploadedAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    @ManyToOne
    @JoinColumn(name = "parent_folder_id")
    private Folder folder;

    @OneToMany(mappedBy = "document")
    private List<ActivityLog> activityLogs;

}

// // package com.examly.springapp.model;

// // import java.time.LocalDateTime;

// // import javax.persistence.Entity;
// // import javax.persistence.GeneratedValue;
// // import javax.persistence.GenerationType;
// // import javax.persistence.Id;
// // import javax.persistence.JoinColumn;
// // import javax.persistence.ManyToOne;

// // import lombok.Getter;
// // import lombok.Setter;

// // @Entity
// // @Getter
// // @Setter
// // public class Document {

// //     @Id
// //     @GeneratedValue(strategy = GenerationType.IDENTITY)
// //     private Long id;

// //     private String name;

// //     private String fileType;

// //     private String fileUrl;

// //     private Long size;

// //     private Boolean isArchived = false;

// //     private LocalDateTime uploadedAt;

// //     @ManyToOne
// //     @JoinColumn(name = "owner_id")
// //     private User owner;

// //     @ManyToOne
// //     @JoinColumn(name = "parent_folder_id")
// //     private Folder parentFolder;

// // }

// package com.examly.springapp.model;

// import java.time.LocalDateTime;

// import javax.persistence.*;

// import lombok.Getter;
// import lombok.Setter;

// @Entity
// @Getter
// @Setter
// public class Document {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private String name;

//     private String fileType;

//     private String fileUrl;

//     private Long size;

//     private Boolean isArchived=false;

//     private LocalDateTime uploadedAt;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name="owner_id")
//     private User owner;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name="parent_folder_id")
//     private Folder parentFolder;
// }