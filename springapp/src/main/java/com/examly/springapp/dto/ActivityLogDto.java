package com.examly.springapp.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ActivityLogDto {

    private Long id;
    private String action;
    private LocalDateTime timestamp;

}