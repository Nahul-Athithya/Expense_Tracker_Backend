package com.expensetracker.mapper;

import com.expensetracker.dto.IncomeDTO;
import com.expensetracker.entity.Income;
import org.springframework.stereotype.Component;

@Component
public class IncomeMapper {
    
    public IncomeDTO toDTO(Income income) {
        if (income == null) {
            return null;
        }
        
        IncomeDTO dto = new IncomeDTO();
        dto.setId(income.getId());
        dto.setAmount(income.getAmount());
        dto.setSource(income.getSource());
        dto.setDescription(income.getDescription());
        dto.setDate(income.getDate());
        dto.setUserId(income.getUser() != null ? income.getUser().getId() : null);
        
        return dto;
    }
    
    public Income toEntity(IncomeDTO dto) {
        if (dto == null) {
            return null;
        }
        
        Income income = new Income();
        income.setId(dto.getId());
        income.setAmount(dto.getAmount());
        income.setSource(dto.getSource());
        income.setDescription(dto.getDescription());
        income.setDate(dto.getDate());
        
        return income;
    }
    
    public void updateEntityFromDTO(IncomeDTO dto, Income income) {
        if (dto == null || income == null) {
            return;
        }
        
        if (dto.getAmount() != null) {
            income.setAmount(dto.getAmount());
        }
        if (dto.getSource() != null) {
            income.setSource(dto.getSource());
        }
        if (dto.getDescription() != null) {
            income.setDescription(dto.getDescription());
        }
        if (dto.getDate() != null) {
            income.setDate(dto.getDate());
        }
    }
}
