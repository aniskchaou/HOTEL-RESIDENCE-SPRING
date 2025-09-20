package com.dev.delta.services;

import com.dev.delta.entities.PaymentReport;
import com.dev.delta.repositories.PaymentReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentReportService {
    @Autowired
    PaymentReportRepository paymentReportRepository;

    public List<PaymentReport> findAll() {
        return paymentReportRepository.findAll();
    }

    public PaymentReport save(PaymentReport entity) {
        return paymentReportRepository.save(entity);
    }

    public void delete(Long id) {
        paymentReportRepository.deleteById(id);
    }

    public PaymentReport findById(Long id) {
        return paymentReportRepository.findById(id).orElse(null);
    }
}
