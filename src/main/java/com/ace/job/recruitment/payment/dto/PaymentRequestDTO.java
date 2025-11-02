package com.ace.job.recruitment.payment.dto;

public class PaymentRequestDTO {
    private String userId;
    private Long planId;
    private String currency;
    private Double amount;
    private String paymentType; // textual from client
    private String email;       // where to send invoice

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public Long getPlanId() { return planId; }
    public void setPlanId(Long planId) { this.planId = planId; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String paymentType) { this.paymentType = paymentType; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
