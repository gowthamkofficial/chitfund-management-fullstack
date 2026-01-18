package com.chitfund.entity;

import lombok.Getter;

@Getter
public enum InstallmentFrequency {
    MONTHLY("Every Month", 1),
    BIMONTHLY("Every 2 Months", 2),
    QUARTERLY("Every 3 Months", 3),
    SEMIANNUAL("Every 6 Months", 6),
    CUSTOM("Custom Gap", null);

    private final String displayName;
    private final Integer months;

    InstallmentFrequency(String displayName, Integer months) {
        this.displayName = displayName;
        this.months = months;
    }
}
