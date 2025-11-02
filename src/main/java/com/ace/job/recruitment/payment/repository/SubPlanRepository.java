package com.ace.job.recruitment.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ace.job.recruitment.payment.entity.SubscriptionPlan;

public interface SubPlanRepository extends JpaRepository<SubscriptionPlan, Long> {
}
