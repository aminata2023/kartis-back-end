package com.example.paiement.de.ticket.controller;


import com.example.paiement.de.ticket.dto.request.ForgotPasswordRequest;
import com.example.paiement.de.ticket.dto.request.VerifyOtpRequest;
import com.example.paiement.de.ticket.dto.request.ResetPasswordRequest;

import com.example.paiement.de.ticket.service.PasswordResetService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/password")
@RequiredArgsConstructor
public class PasswordResetController {

    private final PasswordResetService passwordResetService;

    @PostMapping("/forgot")
    public String forgotPassword(@RequestBody ForgotPasswordRequest request) {
        return passwordResetService.generateOtp(request);
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestBody VerifyOtpRequest request) {
        return passwordResetService.verifyOtp(request);
    }

    @PostMapping("/reset")
    public String resetPassword(@RequestBody ResetPasswordRequest request) {
        return passwordResetService.resetPassword(request);
    }
}

