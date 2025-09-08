package com.example.paiement.de.ticket.dto.request;

import lombok.Data;

@Data
public class VerifyOtpRequest {
    private String telephone;
    private String otp;
}
