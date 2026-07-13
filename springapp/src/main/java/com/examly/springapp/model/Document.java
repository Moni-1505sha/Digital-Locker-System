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
// public class Document {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private String name;

//     private String fileType;

//     private String fileUrl;

//     private Long size;

//     private Boolean isArchived = false;

//     private LocalDateTime uploadedAt;

//     @ManyToOne
//     @JoinColumn(name = "owner_id")
//     private User owner;

//     @ManyToOne
//     @JoinColumn(name = "parent_folder_id")
//     private Folder parentFolder;

// }

package com.examly.springapp.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String filename;

    private String email;

    @Lob
    private byte[] fileData;

}