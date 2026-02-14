package com.expensetracker.mapper;

import com.expensetracker.dto.ExpenseDTO;
import com.expensetracker.entity.Expense;
import org.springframework.stereotype.Component;

@Component
public class ExpenseMapper {
    
    public ExpenseDTO toDTO(Expense expense) {
        if (expense == null) {
            return null;
        }
        
        ExpenseDTO dto = new ExpenseDTO();
        dto.setId(expense.getId());
        dto.setAmount(expense.getAmount());
        dto.setCategory(expense.getCategory());
        dto.setDescription(expense.getDescription());
        dto.setDate(expense.getDate());
        dto.setUserId(expense.getUser() != null ? expense.getUser().getId() : null);
        
        return dto;
    }
    
    public Expense toEntity(ExpenseDTO dto) {
        if (dto == null) {
            return null;
        }
        
        Expense expense = new Expense();
        expense.setId(dto.getId());
        expense.setAmount(dto.getAmount());
        expense.setCategory(dto.getCategory());
        expense.setDescription(dto.getDescription());
        expense.setDate(dto.getDate());
        
        return expense;
    }
    
    public void updateEntityFromDTO(ExpenseDTO dto, Expense expense) {
        if (dto == null || expense == null) {
            return;
        }
        
        if (dto.getAmount() != null) {
            expense.setAmount(dto.getAmount());
        }
        if (dto.getCategory() != null) {
            expense.setCategory(dto.getCategory());
        }
        if (dto.getDescription() != null) {
            expense.setDescription(dto.getDescription());
        }
        if (dto.getDate() != null) {
            expense.setDate(dto.getDate());
        }
    }
}
