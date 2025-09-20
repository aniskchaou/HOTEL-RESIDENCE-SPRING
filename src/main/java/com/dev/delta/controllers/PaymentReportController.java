package com.dev.delta.controllers;

import com.dev.delta.entities.PaymentReport;
import com.dev.delta.services.PaymentReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/paymentreport")
public class PaymentReportController {
    @Autowired
    PaymentReportService paymentReportService;

    @GetMapping
    public List<PaymentReport> getAll() {
        return paymentReportService.findAll();
    }

    @PostMapping
    public PaymentReport create(@RequestBody PaymentReport entity) {
        return paymentReportService.save(entity);
    }

    @GetMapping("/{id}")
    public PaymentReport getById(@PathVariable Long id) {
        return paymentReportService.findById(id);
    }

    @PutMapping("/{id}")
    public PaymentReport update(@PathVariable Long id, @RequestBody PaymentReport entity) {
        entity.setId(id);
        return paymentReportService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        paymentReportService.delete(id);
    }
}
