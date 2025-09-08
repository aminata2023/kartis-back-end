package com.example.paiement.de.ticket.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;



@Service
public class OtpService {

    private final Map<String, OtpData> otpStorage = new HashMap<>();

    @Value("${security.otp.expiration-time}")
    private long otpExpirationTime;

    // Génération d’OTP
    public String generateOtp(String phoneNumber) {
        String otp = String.valueOf((int) (Math.random() * 9000) + 1000); // OTP 4 chiffres
        LocalDateTime expirationTime = LocalDateTime.now().plusNanos(otpExpirationTime * 1_000_000);

        otpStorage.put(phoneNumber, new OtpData(otp, expirationTime));
        return otp;
    }

    // Validation d’OTP
    public boolean validateOtp(String phoneNumber, String otp) {
        OtpData otpData = otpStorage.get(phoneNumber);

        if (otpData == null) return false;

        // Vérifier expiration
        if (LocalDateTime.now().isAfter(otpData.getExpirationTime())) {
            otpStorage.remove(phoneNumber); // supprimé si expiré
            return false;
        }

        boolean isValid = otpData.getOtp().equals(otp);

        // ⚡ Supprimer après usage réussi (sécurité)
        if (isValid) {
            otpStorage.remove(phoneNumber);
        }

        return isValid;
    }

    // Classe interne pour stocker OTP et expiration
    private static class OtpData {
        private final String otp;
        private final LocalDateTime expirationTime;

        public OtpData(String otp, LocalDateTime expirationTime) {
            this.otp = otp;
            this.expirationTime = expirationTime;
        }

        public String getOtp() { return otp; }
        public LocalDateTime getExpirationTime() { return expirationTime; }
    }
}
