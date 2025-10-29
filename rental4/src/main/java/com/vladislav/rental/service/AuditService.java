package com.vladislav.rental.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vladislav.rental.entity.AuditLog;
import com.vladislav.rental.repository.AuditLogRepository;

@Service
public class AuditService {

    private final AuditLogRepository auditRepo;

    public AuditService(AuditLogRepository auditRepo) {
        this.auditRepo = auditRepo;
    }

    @Transactional
    public void record(String username, String method, String path, String params) {
        AuditLog log = new AuditLog(username, method, path, params);
        auditRepo.save(log);
    }
}
