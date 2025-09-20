package com.dev.delta.repositories;

import com.dev.delta.entities.Reports;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportsRepository extends JpaRepository<Reports, Long> {
}
