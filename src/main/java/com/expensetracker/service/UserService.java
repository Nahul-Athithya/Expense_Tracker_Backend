package com.expensetracker.service;

import com.expensetracker.dto.AuthDTO;
import com.expensetracker.dto.JwtResponseDTO;
import com.expensetracker.dto.UserDTO;

public interface UserService {
    JwtResponseDTO register(AuthDTO authDTO);
    JwtResponseDTO login(AuthDTO authDTO);
    UserDTO getUserById(Long id);
    UserDTO getCurrentUser(String username);
    UserDTO updateUser(Long id, UserDTO userDTO);
    void deleteUser(Long id);
}
