package com.example.paiement.de.ticket.controller;

import com.example.paiement.de.ticket.dto.VilleDto;

import com.example.paiement.de.ticket.service.VilleService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ville")
public class VilleController {

    @Autowired
    private VilleService villeService;


   
        @GetMapping("/findAll")
    public ResponseEntity<List<VilleDto>> findAll(){
        return ResponseEntity.ok(
                villeService.findAll().stream().map(VilleDto::fromEntity).toList()
        );
    }

    // //    @PostMapping("/creerVille")
// //    public ResponseEntity<String> creerUnVoyage(){
// //      villeService.creerStatutVilles();
// //      return ResponseEntity.ok("ville creee avec succes");
// //
// //    }

// //    @PostMapping("/createAll")
// //    public ResponseEntity<String>creerTypeVille(){
// //        villeService.creerStatutVilles();
// //        return ResponseEntity.ok("Ville creer avec succes ");
// //    }

// //    public VilleController(VilleService villeService) {
// //        this.villeService = villeService;
// //    }
// //    @PostMapping("/createAll")
// //    public ResponseEntity<String> creerToutesVilles() {
// //        try {
// //            villeService.creerStatutVilles();
// //            return ResponseEntity.ok("Toutes les villes ont été créées avec succès.");
// //        } catch (Exception e) {
// //            // En cas d'erreur lors de la création des villes, retournez une réponse d'erreur
// //            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Une erreur s'est produite lors de la création des villes.");
// //        }
// //    }

// //    @PostMapping("/creer")
// //    public ResponseEntity<Ville> creerVille(@RequestBody VilleRequest villeRequest) {
// //        Ville nouvelleVille = villeService.create(villeRequest);
// //        return ResponseEntity.ok().body(nouvelleVille);
// //    }


}
