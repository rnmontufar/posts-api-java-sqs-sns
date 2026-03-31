package com.example.postsapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "api_call_logs")
public class ApiCallLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String endpoint;
    private String method;
    private LocalDateTime requestedAt;
    private Integer statusCode;

    public ApiCallLog() {}

    public ApiCallLog(String endpoint, String method, LocalDateTime requestedAt, Integer statusCode) {
        this.endpoint = endpoint;
        this.method = method;
        this.requestedAt = requestedAt;
        this.statusCode = statusCode;
    }

    public Long getId() { return id; }
    public String getEndpoint() { return endpoint; }
    public String getMethod() { return method; }
    public LocalDateTime getRequestedAt() { return requestedAt; }
    public Integer getStatusCode() { return statusCode; }
}
