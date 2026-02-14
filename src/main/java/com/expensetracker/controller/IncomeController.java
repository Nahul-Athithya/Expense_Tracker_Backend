package com.expensetracker.controller;

import com.expensetracker.dto.IncomeDTO;
import com.expensetracker.service.IncomeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/incomes")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class IncomeController {
    
    @Autowired
    private IncomeService incomeService;
    
    @PostMapping
    public ResponseEntity<IncomeDTO> createIncome(
            @Valid @RequestBody IncomeDTO incomeDTO,
            @AuthenticationPrincipal UserDetails userDetails) {
        IncomeDTO created = incomeService.createIncome(incomeDTO, userDetails.getUsername());
        return ResponseEntity.ok(created);
    }
    
    @GetMapping
    public ResponseEntity<List<IncomeDTO>> getAllIncomes(@AuthenticationPrincipal UserDetails userDetails) {
        List<IncomeDTO> incomes = incomeService.getAllIncomes(userDetails.getUsername());
        return ResponseEntity.ok(incomes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<IncomeDTO> getIncomeById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        IncomeDTO income = incomeService.getIncomeById(id, userDetails.getUsername());
        return ResponseEntity.ok(income);
    }
    
    @GetMapping("/date-range")
    public ResponseEntity<List<IncomeDTO>> getIncomesByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @AuthenticationPrincipal UserDetails userDetails) {
        List<IncomeDTO> incomes = incomeService.getIncomesByDateRange(
                userDetails.getUsername(), startDate, endDate);
        return ResponseEntity.ok(incomes);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<IncomeDTO> updateIncome(
            @PathVariable Long id,
            @Valid @RequestBody IncomeDTO incomeDTO,
            @AuthenticationPrincipal UserDetails userDetails) {
        IncomeDTO updated = incomeService.updateIncome(id, incomeDTO, userDetails.getUsername());
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIncome(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        incomeService.deleteIncome(id, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/total")
    public ResponseEntity<Double> getTotalIncome(@AuthenticationPrincipal UserDetails userDetails) {
        Double total = incomeService.getTotalIncome(userDetails.getUsername());
        return ResponseEntity.ok(total);
    }
}
