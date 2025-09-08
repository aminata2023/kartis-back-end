package com.example.paiement.de.ticket.controller;

import com.example.paiement.de.ticket.dto.LoginResponse;
import com.example.paiement.de.ticket.dto.LoginUserDto;
import com.example.paiement.de.ticket.dto.request.UserRequest;
import com.example.paiement.de.ticket.entity.Users;
import com.example.paiement.de.ticket.service.AuthenticationService;
import com.example.paiement.de.ticket.service.JwtService;

import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.Valid;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;



@RequestMapping("/auth")
@RestController
public class AuthenticationController {
    private final JwtService jwtService;
    private final AuthenticationService authenticationService;

    public AuthenticationController(JwtService jwtService, AuthenticationService authenticationService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }

    @Operation(tags = {"Authentification"})
    @PostMapping("/signupClient")
    public ResponseEntity<String> signup(@RequestBody UserRequest userRequest) {
        try {
            authenticationService.signupClient(userRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body("Utilisateur créé avec succès !");
        } catch (RuntimeException e) {
            // En cas d'erreur, renvoie un message d'erreur approprié
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
    @Operation(tags = {"Authentification"})
    @PostMapping("/signupAdmin")
    public ResponseEntity<String> signupAdmin(@RequestBody UserRequest userRequest) {
        try {
            authenticationService.signupAdmin(userRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body("Utilisateur créé avec succès !");
        } catch (RuntimeException e) {
            // En cas d'erreur, renvoie un message d'erreur approprié
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
    @Operation(tags = {"Authentification"})
    @PostMapping("/update")
    public ResponseEntity<?> modifierUser(@RequestBody Map<String, String> requestBody) {
        String currentUsername = requestBody.get("currentUsername");
        String newUsername = requestBody.get("newUsername");
        String newPassword = requestBody.get("newPassword");
    
        try {
          
            authenticationService.updateUser(currentUsername, newUsername, newPassword);
            
            // Retourner l'utilisateur mis à jour
            // return ResponseEntity.ok(UserDTO.fromEntity(updatedUser));
            return ResponseEntity.ok("Informations modifiées avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);  // Gestion des erreurs
        }
    }
    
   

    @Operation(tags = {"Authentification"})
    @PostMapping("/login")

public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginUserDto loginUserDto) {

        Users authenticatedUser = authenticationService.authenticate(loginUserDto);
        String jwtToken = jwtService.generateToken(authenticatedUser);
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(jwtToken);
        // loginResponse.setExpiresIn(jwtService.getExpirationTime());
        return ResponseEntity.ok(loginResponse);
    }


   


    // @Operation(tags = {"Authentification"})
    // @PutMapping("/logout")
    // public ResponseEntity<String> logout(HttpServletRequest request) {
    //     return authenticationService.logout(request);     
    // }


}
