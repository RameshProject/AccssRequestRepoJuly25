package com.example.accessrequest.dto;

import com.example.accessrequest.entity.AccessRequest;
import java.time.LocalDateTime;

public class AccessRequestResponse {
    private Long id;
    private String status;
    private LocalDateTime createdAt;

    public AccessRequestResponse(Long id, String status, LocalDateTime createdAt) {
        this.id = id;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static AccessRequestResponse fromEntity(AccessRequest entity) {
        return new AccessRequestResponse(entity.getId(), entity.getStatus(), entity.getCreatedAt());
    }

    public Long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
