package com.ashendra.carrental.config;

import com.ashendra.carrental.rule.AllowanceExcessMileageRule;
import com.ashendra.carrental.rule.MileageRule;
import com.ashendra.carrental.rule.UnlimitedMileageRule;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MileageRuleConfig {

    @Bean
    @ConditionalOnProperty(name = "rental.mileage-rule", havingValue = "allowance", matchIfMissing = true)
    public MileageRule allowanceExcessMileageRule(
            @Value("${rental.mileage.daily-allowance-km:200}") int dailyAllowanceKm,
            @Value("${rental.mileage.excess-per-km:0.30}") double excessPerKm) {
        return new AllowanceExcessMileageRule(dailyAllowanceKm, excessPerKm);
    }

    @Bean
    @ConditionalOnProperty(name = "rental.mileage-rule", havingValue = "unlimited")
    public MileageRule unlimitedMileageRule() {
        return new UnlimitedMileageRule();
    }
}