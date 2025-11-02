package com.ace.job.recruitment.payment.seed;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ace.job.recruitment.payment.entity.SubscriptionPlan;
import com.ace.job.recruitment.payment.enums.SubPlanDuration;
import com.ace.job.recruitment.payment.repository.SubPlanRepository;

@Component
public class SubscriptionPlanSeeder implements CommandLineRunner {

    @Autowired private SubPlanRepository repo;

    @Override
    public void run(String... args) throws Exception {
        if (repo.count() == 0) {
            SubscriptionPlan p1 = new SubscriptionPlan();
            p1.setPlanName("Starter");
            p1.setPrice(9.99);
            p1.setCurrency("USD");
            p1.setDuration(SubPlanDuration.MONTHLY);
            p1.setFeatures("Basic features suitable for small teams");
            repo.save(p1);

            SubscriptionPlan p2 = new SubscriptionPlan();
            p2.setPlanName("Pro");
            p2.setPrice(29.99);
            p2.setCurrency("USD");
            p2.setDuration(SubPlanDuration.MONTHLY);
            p2.setFeatures("Advanced features, priority support");
            repo.save(p2);
        }
    }
}
