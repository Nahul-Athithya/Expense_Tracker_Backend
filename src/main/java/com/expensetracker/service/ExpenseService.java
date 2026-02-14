package com.expensetracker.service;

import com.expensetracker.dto.ExpenseDTO;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface ExpenseService {
    ExpenseDTO createExpense(ExpenseDTO expenseDTO, String username);
    ExpenseDTO getExpenseById(Long id, String username);
    List<ExpenseDTO> getAllExpenses(String username);
    List<ExpenseDTO> getExpensesByDateRange(String username, LocalDate startDate, LocalDate endDate);
    ExpenseDTO updateExpense(Long id, ExpenseDTO expenseDTO, String username);
    void deleteExpense(Long id, String username);
    Double getTotalExpense(String username);
    Map<String, Double> getCategoryWiseExpenses(String username);
}
