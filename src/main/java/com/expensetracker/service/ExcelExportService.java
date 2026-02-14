package com.expensetracker.service;

import com.expensetracker.dto.ExpenseDTO;
import com.expensetracker.dto.IncomeDTO;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ExcelExportService {
    
    @Autowired
    private IncomeService incomeService;
    
    @Autowired
    private ExpenseService expenseService;
    
    public byte[] exportIncomeToExcel(String username) throws IOException {
        List<IncomeDTO> incomes = incomeService.getAllIncomes(username);
        
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Income Report");
            
            // Create header style
            CellStyle headerStyle = createHeaderStyle(workbook);
            
            // Create header row
            Row headerRow = sheet.createRow(0);
            String[] headers = {"Date", "Source", "Description", "Amount"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }
            
            // Fill data
            int rowNum = 1;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            double total = 0.0;
            
            for (IncomeDTO income : incomes) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(income.getDate().format(formatter));
                row.createCell(1).setCellValue(income.getSource());
                row.createCell(2).setCellValue(income.getDescription() != null ? income.getDescription() : "");
                row.createCell(3).setCellValue(income.getAmount());
                total += income.getAmount();
            }
            
            // Add total row
            Row totalRow = sheet.createRow(rowNum);
            Cell totalLabelCell = totalRow.createCell(2);
            totalLabelCell.setCellValue("Total Income:");
            totalLabelCell.setCellStyle(headerStyle);
            
            Cell totalValueCell = totalRow.createCell(3);
            totalValueCell.setCellValue(total);
            totalValueCell.setCellStyle(headerStyle);
            
            // Auto-size columns
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }
            
            workbook.write(out);
            return out.toByteArray();
        }
    }
    
    public byte[] exportExpenseToExcel(String username) throws IOException {
        List<ExpenseDTO> expenses = expenseService.getAllExpenses(username);
        
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Expense Report");
            
            // Create header style
            CellStyle headerStyle = createHeaderStyle(workbook);
            
            // Create header row
            Row headerRow = sheet.createRow(0);
            String[] headers = {"Date", "Category", "Description", "Amount"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }
            
            // Fill data
            int rowNum = 1;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            double total = 0.0;
            
            for (ExpenseDTO expense : expenses) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(expense.getDate().format(formatter));
                row.createCell(1).setCellValue(expense.getCategory());
                row.createCell(2).setCellValue(expense.getDescription() != null ? expense.getDescription() : "");
                row.createCell(3).setCellValue(expense.getAmount());
                total += expense.getAmount();
            }
            
            // Add total row
            Row totalRow = sheet.createRow(rowNum);
            Cell totalLabelCell = totalRow.createCell(2);
            totalLabelCell.setCellValue("Total Expense:");
            totalLabelCell.setCellStyle(headerStyle);
            
            Cell totalValueCell = totalRow.createCell(3);
            totalValueCell.setCellValue(total);
            totalValueCell.setCellStyle(headerStyle);
            
            // Auto-size columns
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }
            
            workbook.write(out);
            return out.toByteArray();
        }
    }
    
    public byte[] exportSummaryToExcel(String username) throws IOException {
        double totalIncome = incomeService.getTotalIncome(username);
        double totalExpense = expenseService.getTotalExpense(username);
        double balance = 2000000.0 + totalIncome - totalExpense;
        
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Financial Summary");
            
            CellStyle headerStyle = createHeaderStyle(workbook);
            
            // Create header row
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("Description");
            headerRow.createCell(1).setCellValue("Amount");
            headerRow.getCell(0).setCellStyle(headerStyle);
            headerRow.getCell(1).setCellStyle(headerStyle);
            
            // Add data rows
            Row row1 = sheet.createRow(1);
            row1.createCell(0).setCellValue("Initial Balance");
            row1.createCell(1).setCellValue(2000000.0);
            
            Row row2 = sheet.createRow(2);
            row2.createCell(0).setCellValue("Total Income");
            row2.createCell(1).setCellValue(totalIncome);
            
            Row row3 = sheet.createRow(3);
            row3.createCell(0).setCellValue("Total Expense");
            row3.createCell(1).setCellValue(totalExpense);
            
            Row row4 = sheet.createRow(4);
            Cell balanceLabel = row4.createCell(0);
            balanceLabel.setCellValue("Current Balance");
            balanceLabel.setCellStyle(headerStyle);
            Cell balanceValue = row4.createCell(1);
            balanceValue.setCellValue(balance);
            balanceValue.setCellStyle(headerStyle);
            
            // Auto-size columns
            sheet.autoSizeColumn(0);
            sheet.autoSizeColumn(1);
            
            workbook.write(out);
            return out.toByteArray();
        }
    }
    
    private CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        return style;
    }
}
