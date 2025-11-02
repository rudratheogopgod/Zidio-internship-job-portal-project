package com.ace.job.recruitment.payment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ace.job.recruitment.payment.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByUserId(String userId);
}
