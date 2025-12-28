package com.jasper.service;

import com.jasper.dto.BankReportSummaryResponse;
import com.jasper.entity.BankTransaction;
import com.jasper.repository.BankTransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportService {

    private final BankTransactionRepository repository;

    public ReportService(BankTransactionRepository repository) {
        this.repository = repository;
    }

    public List<BankTransaction> getLast30DaysTransactions(String accountNumber) {

        LocalDateTime toDate = LocalDateTime.now();
        LocalDateTime fromDate = toDate.minusDays(30);

        return repository.findLast30Days(
                accountNumber,
                fromDate,
                toDate
        );
    }

    public BankReportSummaryResponse buildSummary(
            List<BankTransaction> transactions
    ) {

        BigDecimal totalDebit = BigDecimal.ZERO;
        BigDecimal totalCredit = BigDecimal.ZERO;

        for (BankTransaction tx : transactions) {
            if ("DEBIT".equalsIgnoreCase(tx.getTransactionType())) {
                totalDebit = totalDebit.add(tx.getAmount());
            } else if ("CREDIT".equalsIgnoreCase(tx.getTransactionType())) {
                totalCredit = totalCredit.add(tx.getAmount());
            }
        }

        BigDecimal currentBalance =
                transactions.isEmpty()
                        ? BigDecimal.ZERO
                        : transactions.get(transactions.size() - 1)
                        .getBalanceAfter();

        return new BankReportSummaryResponse(
                transactions.size(),
                totalDebit,
                totalCredit,
                currentBalance
        );
    }
}

