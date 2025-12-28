package com.jasper.service;

import com.jasper.dto.BankReportSummaryResponse;
import com.jasper.entity.BankTransaction;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



@Service
public class BankReportPdfService {

    public byte[] generatePdf(
            List<BankTransaction> transactions,
            BankReportSummaryResponse summary
    ) {
        try {
            InputStream template =
                    new ClassPathResource("reports/bank_report.jrxml")
                            .getInputStream();

            JasperReport jasperReport =
                    JasperCompileManager.compileReport(template);

            Map<String, Object> params = new HashMap<>();
            params.put("totalTransactions", summary.getTotalTransactions());
            params.put("totalDebit", summary.getTotalDebit());
            params.put("totalCredit", summary.getTotalCredit());
            params.put("currentBalance", summary.getCurrentBalance());

            JRBeanCollectionDataSource dataSource =
                    new JRBeanCollectionDataSource(transactions);

            JasperPrint jasperPrint = JasperFillManager.fillReport(
                    jasperReport,
                    params,
                    dataSource
            );

            return JasperExportManager.exportReportToPdf(jasperPrint);

        } catch (Exception e) {
            throw new RuntimeException("PDF generation failed", e);
        }
    }
}
