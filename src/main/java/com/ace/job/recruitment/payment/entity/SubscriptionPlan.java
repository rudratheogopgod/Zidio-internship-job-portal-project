package com.ace.job.recruitment.payment.entity;

import javax.persistence.*;

import com.ace.job.recruitment.payment.enums.SubPlanDuration;

@Entity
@Table(name = "sub_plan")
public class SubscriptionPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String planName;
    private Double price;
    private String currency;

    @Enumerated(EnumType.STRING)
    private SubPlanDuration duration;

    @Column(length = 2000)
    private String features;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public SubPlanDuration getDuration() { return duration; }
    public void setDuration(SubPlanDuration duration) { this.duration = duration; }
    public String getFeatures() { return features; }
    public void setFeatures(String features) { this.features = features; }
}
