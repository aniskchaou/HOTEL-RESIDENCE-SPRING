package com.dev.delta.services;

import com.dev.delta.entities.AuditLog;
import com.dev.delta.repositories.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
public class AuditLogService {
    @Autowired
    AuditLogRepository auditLogRepository;

    public List<AuditLog> findAll() {
        return auditLogRepository.findAll();
    }

    public AuditLog findById(Long id) {
        return auditLogRepository.findById(id).orElse(null);
    }

    public AuditLog save(AuditLog auditLog) {
        return auditLogRepository.save(auditLog);
    }

    public AuditLog update(Long id, AuditLog auditLog) {
        //auditLog.setId(id);
        return auditLogRepository.save(auditLog);
    }

    public void delete(Long id) {
        auditLogRepository.deleteById(id);
    }
}
