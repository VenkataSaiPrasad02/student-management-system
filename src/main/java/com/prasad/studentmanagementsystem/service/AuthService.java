package com.prasad.studentmanagementsystem.service;

import com.prasad.studentmanagementsystem.dto.AuthRequestDTO;
import com.prasad.studentmanagementsystem.dto.AuthResponseDTO;
import com.prasad.studentmanagementsystem.dto.RegisterRequest;
import jakarta.validation.constraints.Email;

public interface AuthService {
    String register(RegisterRequest request);
    AuthResponseDTO login(AuthRequestDTO requestDTO);
}
