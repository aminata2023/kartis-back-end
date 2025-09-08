package com.example.paiement.de.ticket.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.paiement.de.ticket.dto.CarDto;

import com.example.paiement.de.ticket.dto.request.CarRequest;

import com.example.paiement.de.ticket.entity.Car;

import com.example.paiement.de.ticket.service.CarService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/car")

public class CarController {

  private static final Logger logger = LoggerFactory.getLogger(GareController.class);

  @Autowired
  CarService  carService;
     @Operation(tags = {"Gestion routes administrateur"})
     @PostMapping("/enregistrer_car")
    public ResponseEntity<String> createCar(@RequestBody CarRequest carRequest,HttpServletRequest request) {
        try {
            Car car =carService.createCar(carRequest,request);
            return ResponseEntity.status(HttpStatus.CREATED).body("Car crée avec succès : " + car.getNum_car());
        } catch (RuntimeException e) {
         logger.error("Erreur lors de la création du car: ", e);

            // Préparer la réponse détaillée de l'erreur
            String errorMessage = e.getMessage();
            String stackTrace = getStackTraceAsString(e);

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    "Erreur lors de la création de la compagnie : " + errorMessage + "\n" + stackTrace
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
    @GetMapping("/info_car")
    public ResponseEntity<?> AfficherCar(HttpServletRequest request) {
        try {
            List<CarDto> carDtos = carService.AfficherCar(request);
            
            if (carDtos.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT)
                                     .body("Aucun car enregistré pour la gare.");
            }
            
            return ResponseEntity.ok(carDtos);
            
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
    




}
