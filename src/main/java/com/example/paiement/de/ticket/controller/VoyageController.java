package com.example.paiement.de.ticket.controller;



import com.example.paiement.de.ticket.dto.VoyageDto;
import com.example.paiement.de.ticket.dto.request.PasserReservationRequest;
import com.example.paiement.de.ticket.dto.request.VoyageRequest;

import com.example.paiement.de.ticket.entity.Voyage;
import com.example.paiement.de.ticket.service.VoyageService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Date;
import java.util.List;


@RestController
@RequestMapping("/api/v1/voyage")
public class VoyageController {
    private static final Logger logger = LoggerFactory.getLogger(GareController.class);
    @Autowired
    private VoyageService voyageService;

 @Operation(tags = {"Gestion routes administrateur"})
    @PostMapping("/programmer_voyage")
    public ResponseEntity<String> createVoyage(@RequestBody VoyageRequest voyageRequest,HttpServletRequest request) {
        try {
            Voyage voyage = voyageService.create(voyageRequest,request);
            return ResponseEntity.status(HttpStatus.CREATED).body("Voyage enregistrée avec succès : " + voyage.getNumeroVoyage());
        } catch (RuntimeException e) {
            logger.error("Erreur lors de l'enregistrement du voyage: ", e);

            // Préparer la réponse détaillée de l'erreur
            String errorMessage = e.getMessage();
            String stackTrace = getStackTraceAsString(e);

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    "Erreur lors de l'enregistrement du voyage : " + errorMessage + "\n" + stackTrace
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
    @PostMapping("/assigner_car")
    public ResponseEntity<String> assignCarsToVoyages(HttpServletRequest request) {
        try {
            // Appeler la méthode du service pour assigner les cars
            voyageService.AssignerCar(request);

            // Vérification finale après assignation
            long voyagesSansCars = voyageService.getVoyagesSansCarsCount();
            if (voyagesSansCars > 0) {
                return ResponseEntity.ok("Impossible tous les cars disponibles ont été déjà assignés: cars indisponibles");
            } else {
                return ResponseEntity.ok("Tous les voyages ont été assignés à des cars.");
            }
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    
    @Operation(tags = {"Gestion routes administrateur"})
    @GetMapping("/liste_voyage")
    public ResponseEntity<?> AfficherVoyage(HttpServletRequest request) {
        try {
            List<VoyageDto> voyageDtos = voyageService.findAll(request);
            
            if (voyageDtos.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT)
                                     .body("Aucun car enregistré pour la gare.");
            }
            
            return ResponseEntity.ok(voyageDtos);
            
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                                 .body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Une erreur interne s'est produite.");
        }
    }

    @Operation(tags = {"Gestion routes client"})
     @PostMapping("/liste_voyages_disponibles")
public ResponseEntity<?> passerReservation(@RequestBody PasserReservationRequest passerReservationRequest) {
    // Extraire les paramètres du DTO
    String villeDepart = passerReservationRequest.getVilleDepart();
    String villeArrivee = passerReservationRequest.getVilleArrivee();
    Date dateDepart =  passerReservationRequest.getDateDepart();

    // Vérifier si la date de départ est antérieure à la date actuelle
    Date today = new Date(System.currentTimeMillis());
    if (dateDepart.before(today)) {
        return new ResponseEntity<>("La date de départ ne peut pas être antérieure à la date actuelle", HttpStatus.BAD_REQUEST);
    }

    // Appeler la méthode du service
    List<VoyageDto> voyages = voyageService.AfficherPourPayerTicket(villeDepart, villeArrivee, dateDepart);

    // Vérifier les résultats et retourner une réponse appropriée
    if (voyages.isEmpty()) {
        return new ResponseEntity<>("Aucun voyage programmé pour ce jour", HttpStatus.NOT_FOUND);
    }

    return ResponseEntity.ok(voyages);
}



    }


