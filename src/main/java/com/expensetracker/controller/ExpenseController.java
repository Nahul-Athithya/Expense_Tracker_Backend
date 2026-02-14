package com.expensetracker.controller;

import com.expensetracker.dto.ExpenseDTO;
import com.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class ExpenseController {
    
    @Autowired
    private ExpenseService expenseService;
    
    @PostMapping
    public ResponseEntity<ExpenseDTO> createExpense(
            @Valid @RequestBody ExpenseDTO expenseDTO,
            @AuthenticationPrincipal UserDetails userDetails) {
        ExpenseDTO created = expenseService.createExpense(expenseDTO, userDetails.getUsername());
        return ResponseEntity.ok(created);
    }
    
    @GetMapping
    public ResponseEntity<List<ExpenseDTO>> getAllExpenses(@AuthenticationPrincipal UserDetails userDetails) {
        List<ExpenseDTO> expenses = expenseService.getAllExpenses(userDetails.getUsername());
        return ResponseEntity.ok(expenses);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseDTO> getExpenseById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        ExpenseDTO expense = expenseService.getExpenseById(id, userDetails.getUsername());
        return ResponseEntity.ok(expense);
    }
    
    @GetMapping("/date-range")
    public ResponseEntity<List<ExpenseDTO>> getExpensesByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @AuthenticationPrincipal UserDetails userDetails) {
        List<ExpenseDTO> expenses = expenseService.getExpensesByDateRange(
                userDetails.getUsername(), startDate, endDate);
        return ResponseEntity.ok(expenses);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseDTO> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseDTO expenseDTO,
            @AuthenticationPrincipal UserDetails userDetails) {
        ExpenseDTO updated = expenseService.updateExpense(id, expenseDTO, userDetails.getUsername());
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        expenseService.deleteExpense(id, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/total")
    public ResponseEntity<Double> getTotalExpense(@AuthenticationPrincipal UserDetails userDetails) {
        Double total = expenseService.getTotalExpense(userDetails.getUsername());
        return ResponseEntity.ok(total);
    }
    
    @GetMapping("/category-wise")
    public ResponseEntity<Map<String, Double>> getCategoryWiseExpenses(
            @AuthenticationPrincipal UserDetails userDetails) {
        Map<String, Double> categoryExpenses = expenseService.getCategoryWiseExpenses(userDetails.getUsername());
        return ResponseEntity.ok(categoryExpenses);
    }
}
