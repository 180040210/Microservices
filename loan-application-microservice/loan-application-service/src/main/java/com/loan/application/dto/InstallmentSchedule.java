package com.loan.application.dto;

import java.util.List;

public class InstallmentSchedule {

    private List<InstallmentEntry> scheduleEntries;

    public InstallmentSchedule() {
    }

    public InstallmentSchedule(List<InstallmentEntry> scheduleEntries) {
        this.scheduleEntries = scheduleEntries;
    }

    public List<InstallmentEntry> getScheduleEntries() {
        return scheduleEntries;
    }

    public void setScheduleEntries(List<InstallmentEntry> scheduleEntries) {
        this.scheduleEntries = scheduleEntries;
    }
}