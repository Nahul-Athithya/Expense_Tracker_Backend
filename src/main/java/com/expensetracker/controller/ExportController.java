package com.expensetracker.controller;

import com.expensetracker.service.ExcelExportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/export")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class ExportController {
    
    @Autowired
    private ExcelExportService excelExportService;
    
    @GetMapping("/income")
    public ResponseEntity<byte[]> exportIncome(@AuthenticationPrincipal UserDetails userDetails) throws IOException {
        byte[] data = excelExportService.exportIncomeToExcel(userDetails.getUsername());
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "income_report.xlsx");
        
        return ResponseEntity.ok()
                .headers(headers)
                .body(data);
    }
    
    @GetMapping("/expense")
    public ResponseEntity<byte[]> exportExpense(@AuthenticationPrincipal UserDetails userDetails) throws IOException {
        byte[] data = excelExportService.exportExpenseToExcel(userDetails.getUsername());
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "expense_report.xlsx");
        
        return ResponseEntity.ok()
                .headers(headers)
                .body(data);
    }
    
    @GetMapping("/summary")
    public ResponseEntity<byte[]> exportSummary(@AuthenticationPrincipal UserDetails userDetails) throws IOException {
        byte[] data = excelExportService.exportSummaryToExcel(userDetails.getUsername());
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "financial_summary.xlsx");
        
        return ResponseEntity.ok()
                .headers(headers)
                .body(data);
    }
}
