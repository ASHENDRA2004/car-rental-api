package com.ashendra.carrental.rule;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MileageRuleTest {

    private final MileageRule allowanceRule = new AllowanceExcessMileageRule(200, 0.30);
    private final MileageRule unlimitedRule = new UnlimitedMileageRule();

    @Test
    void noChargeWhenWithinAllowance() {
        assertEquals(0.0, allowanceRule.excessCharge(3, 600), 0.001);
    }

    @Test
    void chargesForEveryKmOverAllowance() {
        assertEquals(45.0, allowanceRule.excessCharge(3, 750), 0.001);
    }

    @Test
    void unlimitedRuleNeverCharges() {
        assertEquals(0.0, unlimitedRule.excessCharge(3, 5000), 0.001);
    }
}
