package com.jasper.controller;

import com.jasper.dto.BankReportSummaryResponse;
import com.jasper.entity.BankTransaction;
import com.jasper.service.BankReportPdfService;
import com.jasper.service.ReportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;
    private final BankReportPdfService pdfService;

    public ReportController(ReportService reportService,
                            BankReportPdfService pdfService) {
        this.reportService = reportService;
        this.pdfService = pdfService;
    }

    @GetMapping(value = "/bank/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> downloadBankReportPdf(
            @RequestParam String accountNumber
    ) {

        // 1️⃣ Fetch last 30 days transactions
        List<BankTransaction> transactions =
                reportService.getLast30DaysTransactions(accountNumber);

        // 2️⃣ Build summary from those transactions
        BankReportSummaryResponse summary =
                reportService.buildSummary(transactions);

        // 3️⃣ Generate paginated PDF
        byte[] pdf =
                pdfService.generatePdf(transactions, summary);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=bank-statement.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
