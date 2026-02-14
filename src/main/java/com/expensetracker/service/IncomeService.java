package com.expensetracker.service;

import com.expensetracker.dto.IncomeDTO;

import java.time.LocalDate;
import java.util.List;

public interface IncomeService {
    IncomeDTO createIncome(IncomeDTO incomeDTO, String username);
    IncomeDTO getIncomeById(Long id, String username);
    List<IncomeDTO> getAllIncomes(String username);
    List<IncomeDTO> getIncomesByDateRange(String username, LocalDate startDate, LocalDate endDate);
    IncomeDTO updateIncome(Long id, IncomeDTO incomeDTO, String username);
    void deleteIncome(Long id, String username);
    Double getTotalIncome(String username);
}
