package com.example.paiement.de.ticket.service;

import com.example.paiement.de.ticket.dto.request.ForgotPasswordRequest;
import com.example.paiement.de.ticket.dto.request.VerifyOtpRequest;
import com.example.paiement.de.ticket.dto.request.ResetPasswordRequest;
import com.example.paiement.de.ticket.repository.UserRepository;
import com.example.paiement.de.ticket.entity.Users;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class PasswordResetService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final OtpService otpService; // Injection du service OTP

    // Étape 1 : Générer un OTP
    public String generateOtp(ForgotPasswordRequest request) {
        Users user = userRepository.findBytelephone(request.getTelephone())
                .orElseThrow(() -> new RuntimeException("Numéro de téléphone non trouvé"));

        String otp = otpService.generateOtp(user.getTelephone());

        // TODO: envoyer OTP par SMS
        System.out.println("✅ OTP généré : " + otp);

        return "OTP envoyé au numéro " + user.getTelephone();
    }

    // Étape 2 : Vérifier OTP
    public String verifyOtp(VerifyOtpRequest request) {
        boolean isValid = otpService.validateOtp(request.getTelephone(), request.getOtp());


        if (!isValid) throw new RuntimeException("OTP invalide ou expiré");

        return "OTP validé avec succès ✅";
    }

    // Étape 3 : Réinitialiser mot de passe
    public String resetPassword(ResetPasswordRequest request) {
        Users user = userRepository.findBytelephone(request.getTelephone())
                .orElseThrow(() -> new RuntimeException("Numéro de téléphone non trouvé"));

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        return "Mot de passe modifié avec succès 🎉";
    }
}
