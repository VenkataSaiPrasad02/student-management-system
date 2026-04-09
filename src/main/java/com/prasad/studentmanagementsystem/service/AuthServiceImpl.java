package com.prasad.studentmanagementsystem.service;

import com.prasad.studentmanagementsystem.dto.AuthRequestDTO;
import com.prasad.studentmanagementsystem.dto.AuthResponseDTO;
import com.prasad.studentmanagementsystem.dto.RegisterRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService{
    @Override
    public String register(RegisterRequest request) {

        return "";
    }

    @Override
    public AuthResponseDTO login(AuthRequestDTO requestDTO) {
        return null;
    }
}
