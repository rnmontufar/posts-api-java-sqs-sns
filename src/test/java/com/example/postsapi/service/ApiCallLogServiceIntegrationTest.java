package com.example.postsapi.service;

import com.example.postsapi.model.ApiCallLog;
import com.example.postsapi.repository.ApiCallLogRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class ApiCallLogServiceIntegrationTest {

    @Autowired
    private ApiCallLogService apiCallLogService;

    @Autowired
    private ApiCallLogRepository apiCallLogRepository;

    @Test
    void log_persistsRecordToDatabase() {
        apiCallLogService.log("/api/posts", "GET", 200);

        List<ApiCallLog> logs = apiCallLogRepository.findAll();

        ApiCallLog saved = logs.stream()
                .filter(l -> "/api/posts".equals(l.getEndpoint()) && "GET".equals(l.getMethod()) && l.getStatusCode() == 200)
                .findFirst()
                .orElseThrow(() -> new AssertionError("No matching log record found"));
        assertThat(saved.getEndpoint()).isEqualTo("/api/posts");
        assertThat(saved.getMethod()).isEqualTo("GET");
        assertThat(saved.getStatusCode()).isEqualTo(200);
        assertThat(saved.getRequestedAt()).isNotNull();
    }
}
