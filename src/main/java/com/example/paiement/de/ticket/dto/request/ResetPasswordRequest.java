package com.example.paiement.de.ticket.dto.request;

import lombok.Data;

@Data
public class ResetPasswordRequest {
    private String telephone;
    private String newPassword;
}
