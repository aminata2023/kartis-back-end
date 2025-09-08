// package com.example.paiement.de.ticket.controller;


// import com.example.paiement.de.ticket.dto.ReservationDto;

// import com.example.paiement.de.ticket.dto.request.ReservationRequest;

// import com.example.paiement.de.ticket.entity.Reservation;

// import com.example.paiement.de.ticket.service.ReservationService;

// import jakarta.servlet.http.HttpServletRequest;

// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.beans.factory.annotation.Autowired;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;


// import java.util.List;

// @RestController
// @RequestMapping("/api/v1/reservation")
// public class ReservationController {
// private static final Logger logger = LoggerFactory.getLogger(GareController.class);
//     @Autowired
//     private ReservationService reservationService;

//     // @PostMapping("/creerReservation")
//     // public ResponseEntity<ReservationDto> creerReservation(@RequestBody ReservationRequest reservationRequest) {
//     //     return ResponseEntity.ok(
//     //             ReservationDto.fromEntity(reservationService.create(reservationRequest))
//     //     );
//     // }

//     // @GetMapping("/read")
//     // public ResponseEntity<List<ReservationDto>> findAll(){
//     //     return ResponseEntity.ok(
//     //             reservationService.findAll().stream().map(ReservationDto::fromEntity).toList()
//     //     );
//     // }

//       @PostMapping("/PayerReservation")
//     public ResponseEntity<String> PayerReservation(@RequestBody ReservationRequest reservationRequest){
//      try {
//         Reservation reservation = reservationService.createPaiementReservation(reservationRequest);
//         return ResponseEntity.status(HttpStatus.CREATED).body("Reservation effectuée avec succès : " + reservation.getCodeReservation() + "pour le " + reservation.getVoyage().getDateDepart() + " à " + reservation.getVoyage().getHeure_depart() +", Destination" + reservation.getVoyage().getDestination().getVilleDepart().getNom_Ville()+"-"+reservation.getVoyage().getDestination().getVilleArrivee().getNom_Ville());

// } catch (RuntimeException e) {
//     logger.error("Erreur lors de la reservation: ", e);

//     // Préparer la réponse détaillée de l'erreur
//     String errorMessage = e.getMessage();
//     String stackTrace = getStackTraceAsString(e);

//     return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
//             "Erreur du paiement : " + errorMessage + "\n" + stackTrace
//     );
// }


// }

// private String getStackTraceAsString(Throwable throwable) {
//     StringBuilder sb = new StringBuilder();
//     for (StackTraceElement element : throwable.getStackTrace()) {
//         sb.append(element.toString()).append("\n");
//     }
//     return sb.toString();
// }

//    @GetMapping("/infoUser")
//     public ResponseEntity<?> afficherReservationUser(HttpServletRequest request) {
//         try {
//             // Récupérer la liste des paiements en tant que DTOs
//             List<ReservationDto> reservationdtos = reservationService.infoReservationUser(request);
    
//             // Vérifier si la liste est vide ou non
//             if (reservationdtos.isEmpty()) {
//                 return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Aucun paiement trouvé pour l'utilisateur.");
//             }
    
//             // Retourner la liste de paiements avec un code HTTP 200 OK
//             return ResponseEntity.ok(reservationdtos);
//         } catch (RuntimeException e) {
//             // Préparer la réponse détaillée de l'erreur
//             String errorMessage = e.getMessage();
//             return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erreur lors de la récupération des paiements : " + errorMessage);
//         }
//     }
    
// }