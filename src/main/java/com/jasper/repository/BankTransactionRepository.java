package com.jasper.repository;

import com.jasper.entity.BankTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface BankTransactionRepository
        extends JpaRepository<BankTransaction, Long> {

    @Query("""
  SELECT COUNT(bt)
  FROM BankTransaction bt
  WHERE bt.transactionDate >= :fromDate
""")
    long countFromDate(@Param("fromDate") LocalDateTime fromDate);


    @Query("""
  SELECT COALESCE(SUM(bt.amount), 0)
  FROM BankTransaction bt
  WHERE bt.transactionType = 'DEBIT'
  AND bt.transactionDate >= :fromDate
""")
    BigDecimal totalDebitFromDate(@Param("fromDate") LocalDateTime fromDate);


    @Query("""
  SELECT COALESCE(SUM(bt.amount), 0)
  FROM BankTransaction bt
  WHERE bt.transactionType = 'CREDIT'
  AND bt.transactionDate >= :fromDate
""")
    BigDecimal totalCreditFromDate(@Param("fromDate") LocalDateTime fromDate);


    @Query("""
  SELECT bt.balanceAfter
  FROM BankTransaction bt
  ORDER BY bt.transactionDate DESC
  LIMIT 1
""")
    BigDecimal latestBalance();

    @Query("""
        SELECT t FROM BankTransaction t
        WHERE t.accountNumber = :accountNumber
          AND t.transactionDate >= :fromDate
          AND t.transactionDate < :toDate
        ORDER BY t.transactionDate ASC, t.id ASC
    """)
    List<BankTransaction> findLast30Days(
            @Param("accountNumber") String accountNumber,
            @Param("fromDate") LocalDateTime fromDate,
            @Param("toDate") LocalDateTime toDate
    );
}
