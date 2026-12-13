package com.enterprise.legacy.repository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class AuditLogRepository {
    private final List<String> entries = new ArrayList<>();

    public void record(String entityType, long entityId, String action) {
        entries.add(Instant.now() + " | " + entityType + " | " + entityId + " | " + action);
    }

    public List<String> findAll() {
        return new ArrayList<>(entries);
    }
}
