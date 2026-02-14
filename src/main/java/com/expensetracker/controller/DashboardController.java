package com.expensetracker.controller;

import com.expensetracker.dto.UserDTO;
import com.expensetracker.service.ExpenseService;
import com.expensetracker.service.IncomeService;
import com.expensetracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class DashboardController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private IncomeService incomeService;
    
    @Autowired
    private ExpenseService expenseService;
    
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getDashboardSummary(@AuthenticationPrincipal UserDetails userDetails) {
        UserDTO user = userService.getCurrentUser(userDetails.getUsername());
        Double totalIncome = incomeService.getTotalIncome(userDetails.getUsername());
        Double totalExpense = expenseService.getTotalExpense(userDetails.getUsername());
        Double currentBalance = user.getInitialBalance() + totalIncome - totalExpense;
        
        Map<String, Object> summary = new HashMap<>();
        summary.put("user", user);
        summary.put("totalIncome", totalIncome);
        summary.put("totalExpense", totalExpense);
        summary.put("currentBalance", currentBalance);
        summary.put("initialBalance", user.getInitialBalance());
        
        return ResponseEntity.ok(summary);
    }
}


