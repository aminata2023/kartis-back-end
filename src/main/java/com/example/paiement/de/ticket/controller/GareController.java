package com.example.paiement.de.ticket.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.paiement.de.ticket.dto.GareDto;
import com.example.paiement.de.ticket.dto.request.GareRequest;
import com.example.paiement.de.ticket.entity.Gare;
import com.example.paiement.de.ticket.service.Impl.GareService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/gare")
public class GareController {

    private static final Logger logger = LoggerFactory.getLogger(GareController.class);

    @Autowired
    private GareService gareService;
@Operation(tags = {"Gestion routes administrateur"})
    @PostMapping("/enregistrer_gare")
    public ResponseEntity<String> createGare(@RequestBody GareRequest gareRequest,HttpServletRequest request) {
        try {
            Gare gare = gareService.createGare(gareRequest, request);
            return ResponseEntity.status(HttpStatus.CREATED).body("Gare créée avec succès : " + gare.getNom_gare());
        } catch (RuntimeException e) {
            logger.error("Erreur lors de la création de la gare: ", e);

            // Préparer la réponse détaillée de l'erreur
            String errorMessage = e.getMessage();
            String stackTrace = getStackTraceAsString(e);

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    "Erreur lors de la création de la gare : " + errorMessage + "\n" + stackTrace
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

    @Operation(tags = {"Gestion routes administrateur"})
    @GetMapping("/info_gare")
    public ResponseEntity<Optional<GareDto>> findAll(HttpServletRequest request) {
       Optional<GareDto> gares = gareService.findAll(request);
        return ResponseEntity.ok(gares);
    }

}
