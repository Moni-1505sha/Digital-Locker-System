package com.examly.springapp.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.exception.ActivityLogNotFoundException;
import com.examly.springapp.model.ActivityLog;
import com.examly.springapp.repository.ActivityLogRepository;
import com.examly.springapp.service.ActivityLogService;

@Service
public class ActivityLogServiceImpl implements ActivityLogService {

    private final ActivityLogRepository activityLogRepository;

    public ActivityLogServiceImpl(ActivityLogRepository activityLogRepository) {
        this.activityLogRepository = activityLogRepository;
    }

    @Override
    public ActivityLog saveLog(ActivityLog log) {
        return activityLogRepository.save(log);
    }

    @Override
    public List<ActivityLog> getAllLogs() {
        return activityLogRepository.findAll();
    }

    @Override
    public ActivityLog getLogById(Long id) {

        return activityLogRepository.findById(id)
            .orElseThrow(() ->
                    new ActivityLogNotFoundException("Activity Log not found with id : " + id));
    }
}