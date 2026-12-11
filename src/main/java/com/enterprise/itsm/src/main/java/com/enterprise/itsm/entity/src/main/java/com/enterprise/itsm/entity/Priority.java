
package com.enterprise.itsm.entity;

public enum Priority {

    CRITICAL(2),
    HIGH(8),
    MEDIUM(24),
    LOW(72);

    private final int slaHours;

    Priority(int slaHours) {
        this.slaHours = slaHours;
    }

    public int getSlaHours() {
        return slaHours;
    }
}
