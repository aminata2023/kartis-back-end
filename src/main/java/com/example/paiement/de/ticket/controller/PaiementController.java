package com.example.paiement.de.ticket.controller;

import com.example.paiement.de.ticket.dto.InfoPaiementDTO;
import com.example.paiement.de.ticket.dto.PaiementDto;

import com.example.paiement.de.ticket.dto.request.PaiementRequest;



import com.example.paiement.de.ticket.service.PaiementService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/paiement")
public class PaiementController {

      private static final Logger logger = LoggerFactory.getLogger(GareController.class);

    @Autowired
    private PaiementService paiementService;


@Operation(tags = {"Gestion routes client"})
@PostMapping("/payer_ticket")
public ResponseEntity<?> creerPaiementVoyage(@RequestBody PaiementRequest paiementRequest, HttpServletRequest request) {
    try {
        // Appel de la méthode service pour créer un paiement
        PaiementDto paiement = paiementService.createPaiementVoyage(paiementRequest, request);
        
        // Retourne le paiement sauvegardé avec un statut 201 (Créé)
        return ResponseEntity.status(HttpStatus.CREATED).body(paiement);
    } catch (RuntimeException e) {
        logger.error("Erreur lors du paiement: ", e);

        // Préparer la réponse détaillée de l'erreur
        String errorMessage = e.getMessage();
        String stackTrace = getStackTraceAsString(e);

        // Retourne une réponse d'erreur avec un statut 400 (Mauvaise requête)
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                "Erreur du paiement : " + errorMessage + "\n" + stackTrace
        );
    }
}





private String getStackTraceAsString(Throwable throwable) {
    StringBuilder sb = new StringBuilder();
    for (StackTraceElement element : throwable.getStackTrace()) {
        sb.append(element.toString()).append("\n");
    }
    return sb.toString();
}

  
@Operation(tags = {"Gestion routes client"})
    @GetMapping("/Historique_paiement")
    public ResponseEntity<?> afficherPaiementUser(HttpServletRequest request) {
        try {
            // Récupérer la liste des paiements en tant que DTOs
         List<InfoPaiementDTO> paiementsDtos = paiementService.infoPaiementUser(request);
    
            // Retourner la liste de paiements avec un code HTTP 200 OK
            return ResponseEntity.ok(paiementsDtos);
        } catch (RuntimeException e) {
            // Préparer la réponse détaillée de l'erreur
            String errorMessage = e.getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erreur lors de la récupération des paiements : " + errorMessage);
        }
    }
    @Operation(tags = {"Gestion routes administrateur"})
    @PostMapping("/scanner_ticket")
   
    public ResponseEntity<String> scannBillet(@RequestBody Map<String, String> request, HttpServletRequest httpServletRequest) {
        try {
            // Vérifier si "id_paiement" est présent dans la requête
            String numeroPaiement = request.get("numero");
            if (numeroPaiement == null) {
                throw new IllegalArgumentException("Le numero du paiement est requis.");
            }
    
            // Appeler le service pour scanner le billet en passant l'ID et la requête HTTP
            boolean isScanned = paiementService.ScannBillet(numeroPaiement, httpServletRequest);
    
            if (isScanned) {
                return ResponseEntity.ok("Billet scanné avec succès.");
            } else {
                return ResponseEntity.status(HttpStatus.OK).body("Billet déjà scanné.");
            }
        } catch (IllegalArgumentException e) {
            // Retourner une erreur 400 en cas de problème avec l'ID du paiement
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (RuntimeException e) {
            // Retourner une erreur 400 en cas de problème avec le traitement du billet
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
    
}
