package com.jasper.dto;

import java.math.BigDecimal;

public class BankReportSummaryResponse {

    private long totalTransactions;
    private BigDecimal totalDebit;
    private BigDecimal totalCredit;
    private BigDecimal currentBalance;

    public BankReportSummaryResponse(long totalTransactions,
                                     BigDecimal totalDebit,
                                     BigDecimal totalCredit,
                                     BigDecimal currentBalance) {
        this.totalTransactions = totalTransactions;
        this.totalDebit = totalDebit;
        this.totalCredit = totalCredit;
        this.currentBalance = currentBalance;
    }

    public long getTotalTransactions() {
        return totalTransactions;
    }

    public BigDecimal getTotalDebit() {
        return totalDebit;
    }

    public BigDecimal getTotalCredit() {
        return totalCredit;
    }

    public BigDecimal getCurrentBalance() {
        return currentBalance;
    }
}
