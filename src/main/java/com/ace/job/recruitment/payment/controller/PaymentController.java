package com.ace.job.recruitment.payment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ace.job.recruitment.payment.dto.PaymentRequestDTO;
import com.ace.job.recruitment.payment.dto.PaymentResponseDTO;
import com.ace.job.recruitment.payment.entity.Payment;
import com.ace.job.recruitment.payment.entity.SubscriptionPlan;
import com.ace.job.recruitment.payment.repository.PaymentRepository;
import com.ace.job.recruitment.payment.repository.SubPlanRepository;
import com.ace.job.recruitment.payment.service.PaymentService;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired private PaymentService paymentService;
    @Autowired private SubPlanRepository subPlanRepository;
    @Autowired private PaymentRepository paymentRepository;

    @PostMapping("/process")
    public ResponseEntity<PaymentResponseDTO> process(@RequestBody PaymentRequestDTO dto) {
        return ResponseEntity.ok(paymentService.processPayment(dto));
    }

    @GetMapping("/plans")
    public ResponseEntity<List<SubscriptionPlan>> plans() {
        return ResponseEntity.ok(subPlanRepository.findAll());
    }

    @GetMapping("/history")
    public ResponseEntity<List<Payment>> history(String userId) {
        return ResponseEntity.ok(paymentRepository.findByUserId(userId));
    }
}
