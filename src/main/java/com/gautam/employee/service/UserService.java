package com.gautam.employee.service;

import com.gautam.employee.dto.AuthResponse;
import com.gautam.employee.dto.LoginRequest;
import com.gautam.employee.dto.RegisterRequest;

public interface UserService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}