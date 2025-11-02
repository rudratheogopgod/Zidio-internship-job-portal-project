package com.ace.job.recruitment.payment.service;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ace.job.recruitment.payment.dto.EmailRequestDTO;
import com.ace.job.recruitment.payment.dto.PaymentRequestDTO;
import com.ace.job.recruitment.payment.dto.PaymentResponseDTO;
import com.ace.job.recruitment.payment.entity.Payment;
import com.ace.job.recruitment.payment.enums.PaymentStatus;
import com.ace.job.recruitment.payment.enums.PaymentType;
import com.ace.job.recruitment.payment.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired private PaymentRepository paymentRepository;
    @Autowired private GenerateInvoiceService invoiceService;
    @Autowired private EmailService emailService;

    public PaymentResponseDTO processPayment(PaymentRequestDTO dto) {
        Payment pay = new Payment();
        pay.setUserId(dto.getUserId());
        pay.setPlanId(dto.getPlanId());
        pay.setAmount(dto.getAmount());
        pay.setCurrency(dto.getCurrency());
        try {
            pay.setPaymentType(PaymentType.valueOf(dto.getPaymentType().toUpperCase()));
        } catch (Exception e) {
            pay.setPaymentType(PaymentType.UPI);
        }
        pay.setPaymentStatus(PaymentStatus.SUCCESS);
        pay.setTransactionId(UUID.randomUUID().toString());
        pay.setTimeStamp(LocalDateTime.now());

        paymentRepository.save(pay);

        byte[] pdf = invoiceService.generateInvoice(pay);
        Path invoicesDir = Path.of("Invoices");
        try { Files.createDirectories(invoicesDir); } catch (Exception ignore) {}
        File file = invoicesDir.resolve("Invoice-" + pay.getTransactionId() + ".pdf").toFile();
        try (FileOutputStream fos = new FileOutputStream(file)) { fos.write(pdf); } catch (Exception e) {
            throw new RuntimeException("Error saving invoice", e);
        }

        if (dto.getEmail() != null && !dto.getEmail().isBlank()) {
            EmailRequestDTO email = new EmailRequestDTO(dto.getEmail(), "Your Invoice", "Please find attached your invoice.");
            try { emailService.sendEmailWithAttachmentFile(email, file); } catch (Exception ignored) {}
        }

        PaymentResponseDTO response = new PaymentResponseDTO();
        response.setTransactionId(pay.getTransactionId());
        response.setPaymentStatus(pay.getPaymentStatus());
        response.setCurrency(pay.getCurrency());
        response.setAmount(pay.getAmount());
        return response;
    }
}
