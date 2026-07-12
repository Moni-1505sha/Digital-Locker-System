package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.dto.ActivityLogDto;

public interface ActivityLogService {

    List<ActivityLogDto> getLogsByUser(Long userId);

    List<ActivityLogDto> getLogsByDocument(Long documentId);

}