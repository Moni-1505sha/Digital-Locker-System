package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.dto.ActivityLogDto;
import com.examly.springapp.service.ActivityLogService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/activitylogs")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ActivityLogController {


    private final ActivityLogService activityLogService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ActivityLogDto>> getLogsByUser(@PathVariable Long userId) {
            return ResponseEntity.ok(activityLogService.getLogsByUser(userId));
    }

    @GetMapping("/document/{documentId}")
    public ResponseEntity<List<ActivityLogDto>> getLogsByDocument(@PathVariable Long documentId) {
        return ResponseEntity.ok(activityLogService.getLogsByDocument(documentId));
    }
}