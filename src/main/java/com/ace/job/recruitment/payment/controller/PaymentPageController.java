package com.ace.job.recruitment.payment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ace.job.recruitment.payment.repository.SubPlanRepository;

@Controller
@RequestMapping("/payments")
public class PaymentPageController {

    @Autowired private SubPlanRepository subPlanRepository;

    @GetMapping
    public String plans(Model model) {
        model.addAttribute("plans", subPlanRepository.findAll());
        return "payment/plans";
    }
}
