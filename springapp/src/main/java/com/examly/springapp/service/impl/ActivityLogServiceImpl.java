package com.examly.springapp.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.examly.springapp.dto.ActivityLogDto;
import com.examly.springapp.model.ActivityLog;
import com.examly.springapp.repository.ActivityLogRepository;
import com.examly.springapp.service.ActivityLogService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ActivityLogServiceImpl implements ActivityLogService {


    private final ActivityLogRepository activityLogRepository;



    @Override
    public List<ActivityLogDto> getLogsByUser(Long userId) {


        return activityLogRepository.findByUserId(userId)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

    }





    @Override
    public List<ActivityLogDto> getLogsByDocument(Long documentId) {


        return activityLogRepository.findByDocumentId(documentId)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

    }





    private ActivityLogDto convertToDto(ActivityLog log) {


        ActivityLogDto dto = new ActivityLogDto();


        dto.setId(log.getId());

        dto.setAction(log.getAction());

        dto.setTimestamp(log.getTimestamp());


        return dto;

    }

}