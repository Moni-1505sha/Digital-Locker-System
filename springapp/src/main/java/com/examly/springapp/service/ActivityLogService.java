package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.ActivityLog;

public interface ActivityLogService {

    ActivityLog saveLog(ActivityLog log);

    List<ActivityLog> getAllLogs();

    ActivityLog getLogById(Long id);
}