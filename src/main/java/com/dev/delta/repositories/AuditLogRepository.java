package com.dev.delta.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dev.delta.entities.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}
