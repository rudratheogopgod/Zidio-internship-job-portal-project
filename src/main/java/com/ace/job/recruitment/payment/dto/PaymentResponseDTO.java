package com.ace.job.recruitment.payment.dto;

import com.ace.job.recruitment.payment.enums.PaymentStatus;

public class PaymentResponseDTO {
    private String transactionId;
    private PaymentStatus paymentStatus;
    private String currency;
    private Double amount;

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}
