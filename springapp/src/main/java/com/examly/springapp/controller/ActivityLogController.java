package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.ActivityLog;
import com.examly.springapp.service.ActivityLogService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/activity")
@CrossOrigin("*")
@Tag(name = "Activity Log Controller", description = "APIs for activity logs")
public class ActivityLogController {

    @Autowired
    private ActivityLogService activityLogService;

    @PostMapping
    public ActivityLog saveLog(@RequestBody ActivityLog log){
        return activityLogService.saveLog(log);
    }

    @Operation(summary = "Get all activity logs")
    @GetMapping
    public List<ActivityLog> getAllLogs(){
        return activityLogService.getAllLogs();
    }

    @GetMapping("/{id}")
    public Optional<ActivityLog> getLog(@PathVariable Long id){
        return activityLogService.getLogById(id);
    }

}