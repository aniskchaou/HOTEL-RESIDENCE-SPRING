package com.dev.delta.repositories;

import com.dev.delta.entities.PaymentReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentReportRepository extends JpaRepository<PaymentReport, Long> {
}
