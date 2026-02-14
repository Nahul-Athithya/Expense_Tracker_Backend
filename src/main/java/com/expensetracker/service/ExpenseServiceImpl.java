package com.expensetracker.service;

import com.expensetracker.dto.ExpenseDTO;
import com.expensetracker.entity.Expense;
import com.expensetracker.entity.User;
import com.expensetracker.exception.ResourceNotFoundException;
import com.expensetracker.mapper.ExpenseMapper;
import com.expensetracker.repository.ExpenseRepository;
import com.expensetracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ExpenseServiceImpl implements ExpenseService {
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ExpenseMapper expenseMapper;
    
    private User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
    }
    
    @Override
    @Transactional
    public ExpenseDTO createExpense(ExpenseDTO expenseDTO, String username) {
        User user = getUserByUsername(username);
        
        Expense expense = expenseMapper.toEntity(expenseDTO);
        expense.setUser(user);
        
        expense = expenseRepository.save(expense);
        return expenseMapper.toDTO(expense);
    }
    
    @Override
    public ExpenseDTO getExpenseById(Long id, String username) {
        User user = getUserByUsername(username);
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", "id", id));
        
        if (!expense.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Expense not found for this user");
        }
        
        return expenseMapper.toDTO(expense);
    }
    
    @Override
    public List<ExpenseDTO> getAllExpenses(String username) {
        User user = getUserByUsername(username);
        List<Expense> expenses = expenseRepository.findByUserOrderByDateDesc(user);
        return expenses.stream()
                .map(expenseMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<ExpenseDTO> getExpensesByDateRange(String username, LocalDate startDate, LocalDate endDate) {
        User user = getUserByUsername(username);
        List<Expense> expenses = expenseRepository.findByUserAndDateBetweenOrderByDateDesc(user, startDate, endDate);
        return expenses.stream()
                .map(expenseMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional
    public ExpenseDTO updateExpense(Long id, ExpenseDTO expenseDTO, String username) {
        User user = getUserByUsername(username);
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", "id", id));
        
        if (!expense.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Expense not found for this user");
        }
        
        expenseMapper.updateEntityFromDTO(expenseDTO, expense);
        expense = expenseRepository.save(expense);
        
        return expenseMapper.toDTO(expense);
    }
    
    @Override
    @Transactional
    public void deleteExpense(Long id, String username) {
        User user = getUserByUsername(username);
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", "id", id));
        
        if (!expense.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Expense not found for this user");
        }
        
        expenseRepository.delete(expense);
    }
    
    @Override
    public Double getTotalExpense(String username) {
        User user = getUserByUsername(username);
        List<Expense> expenses = expenseRepository.findByUserOrderByDateDesc(user);
        return expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }
    
    @Override
    public Map<String, Double> getCategoryWiseExpenses(String username) {
        User user = getUserByUsername(username);
        List<Object[]> results = expenseRepository.findCategoryWiseExpenses(user);
        
        Map<String, Double> categoryExpenses = new HashMap<>();
        for (Object[] result : results) {
            String category = (String) result[0];
            Double amount = (Double) result[1];
            categoryExpenses.put(category, amount);
        }
        
        return categoryExpenses;
    }
}
