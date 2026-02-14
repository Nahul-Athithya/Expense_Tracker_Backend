package com.expensetracker.service;

import com.expensetracker.dto.IncomeDTO;
import com.expensetracker.entity.Income;
import com.expensetracker.entity.User;
import com.expensetracker.exception.ResourceNotFoundException;
import com.expensetracker.mapper.IncomeMapper;
import com.expensetracker.repository.IncomeRepository;
import com.expensetracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class IncomeServiceImpl implements IncomeService {
    
    @Autowired
    private IncomeRepository incomeRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private IncomeMapper incomeMapper;
    
    private User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
    }
    
    @Override
    @Transactional
    public IncomeDTO createIncome(IncomeDTO incomeDTO, String username) {
        User user = getUserByUsername(username);
        
        Income income = incomeMapper.toEntity(incomeDTO);
        income.setUser(user);
        
        income = incomeRepository.save(income);
        return incomeMapper.toDTO(income);
    }
    
    @Override
    public IncomeDTO getIncomeById(Long id, String username) {
        User user = getUserByUsername(username);
        Income income = incomeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Income", "id", id));
        
        if (!income.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Income not found for this user");
        }
        
        return incomeMapper.toDTO(income);
    }
    
    @Override
    public List<IncomeDTO> getAllIncomes(String username) {
        User user = getUserByUsername(username);
        List<Income> incomes = incomeRepository.findByUserOrderByDateDesc(user);
        return incomes.stream()
                .map(incomeMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<IncomeDTO> getIncomesByDateRange(String username, LocalDate startDate, LocalDate endDate) {
        User user = getUserByUsername(username);
        List<Income> incomes = incomeRepository.findByUserAndDateBetweenOrderByDateDesc(user, startDate, endDate);
        return incomes.stream()
                .map(incomeMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional
    public IncomeDTO updateIncome(Long id, IncomeDTO incomeDTO, String username) {
        User user = getUserByUsername(username);
        Income income = incomeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Income", "id", id));
        
        if (!income.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Income not found for this user");
        }
        
        incomeMapper.updateEntityFromDTO(incomeDTO, income);
        income = incomeRepository.save(income);
        
        return incomeMapper.toDTO(income);
    }
    
    @Override
    @Transactional
    public void deleteIncome(Long id, String username) {
        User user = getUserByUsername(username);
        Income income = incomeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Income", "id", id));
        
        if (!income.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Income not found for this user");
        }
        
        incomeRepository.delete(income);
    }
    
    @Override
    public Double getTotalIncome(String username) {
        User user = getUserByUsername(username);
        List<Income> incomes = incomeRepository.findByUserOrderByDateDesc(user);
        return incomes.stream()
                .mapToDouble(Income::getAmount)
                .sum();
    }
}
