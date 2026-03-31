package com.example.postsapi.service;

import com.example.postsapi.model.ApiCallLog;
import com.example.postsapi.repository.ApiCallLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ApiCallLogService {

    private final ApiCallLogRepository repository;

    public ApiCallLogService(ApiCallLogRepository repository) {
        this.repository = repository;
    }

    public void log(String endpoint, String method, int statusCode) {
        repository.save(new ApiCallLog(endpoint, method, LocalDateTime.now(), statusCode));
    }
}
