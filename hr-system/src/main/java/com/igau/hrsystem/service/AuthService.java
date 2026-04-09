package com.igau.hrsystem.service;

import com.igau.hrsystem.dto.request.AuthRequest;
import com.igau.hrsystem.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse register(AuthRequest.Register request);
    AuthResponse login(AuthRequest.Login request);
}
