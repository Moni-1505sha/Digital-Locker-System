package com.examly.springapp.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentDto {

    private Long id;
    private String name;
    private String fileType;
    private Long size;
    private String fileUrl;

}