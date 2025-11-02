package com.ace.job.recruitment.payment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ace.job.recruitment.payment.entity.Payment;
import com.ace.job.recruitment.payment.repository.PaymentRepository;
import com.ace.job.recruitment.payment.service.GenerateInvoiceService;

@RestController
@RequestMapping("/invoice")
public class GenerateInvoiceController {

    @Autowired private GenerateInvoiceService invoiceService;
    @Autowired private PaymentRepository paymentRepository;

    @GetMapping("/{paymentId}")
    public ResponseEntity<byte[]> download(@PathVariable Long paymentId) {
        Payment pay = paymentRepository.findById(paymentId)
            .orElseThrow(() -> new RuntimeException("Payment not found"));
        byte[] pdf = invoiceService.generateInvoice(pay);
        return ResponseEntity.ok()
            .header("Content-Disposition", "attachment; filename=invoice-" + pay.getTransactionId() + ".pdf")
            .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
            .body(pdf);
    }
}
