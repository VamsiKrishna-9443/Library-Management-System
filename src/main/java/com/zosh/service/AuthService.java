package com.zosh.service;

import com.zosh.payload.dto.UserDTO;
import com.zosh.payload.response.AuthResponse;

public interface AuthService {

    AuthResponse login(String username, String password);
    AuthResponse signUp(UserDTO req);

    void createPasswordResetToken(String email);
    void resetPasswordToken(String token,String newPassword);

}
