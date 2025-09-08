// package com.example.paiement.de.ticket.dto;

// import com.example.paiement.de.ticket.entity.Reservation;
// import lombok.Builder;
// import lombok.Data;

// import java.util.Date;

// @Data
// @Builder
// public class ReservationDto {
//     private Double nombreReservation;
//     private String codeReservation;
//     private VilleDto villeDepart;
//     private VilleDto villeArrivee;
//     private Date dateDepart;
//     private String nomCompagnie;
// //    private VoyageDto voyage;

//     public static ReservationDto fromEntity(Reservation reservation){
//         return ReservationDto.builder()
//                 .nombreReservation(reservation.getNombreReservation())
//                 .codeReservation(reservation.getCodeReservation())
//                 .villeDepart(VilleDto.fromEntity(reservation.getVilleDepart()))
//                 .villeArrivee(VilleDto.fromEntity(reservation.getVilleArrivee()))
//                 .dateDepart(reservation.getDateDepart())
//                 .nomCompagnie(reservation.getCompagnie().getNomCompagnie())
//                //.voyage(VoyageDto.fromEntity(reservation.getVoyage()))
//                 .build();
//     }
// }
package com.example.paiement.de.ticket.dto;

import com.example.paiement.de.ticket.entity.Reservation;
import lombok.Builder;
import lombok.Data;

import java.time.LocalTime;
import java.util.Date;

@Data
@Builder
public class ReservationDto {

    private String codeReservation;
    private String Ville_depart;
    private String Ville_arrivée;
    private Date dateDepart;
    private LocalTime heureDepart;

    private Long Montant_à_payer ;
    private Long tarif;
    private String nomCompagnie;
    private String imma_car;
    private Long nbre_place_reservé;
    private String Nom_gare;
    private String Nom_client;

    public static ReservationDto fromEntity(Reservation reservation){
        return ReservationDto.builder()
               
                .codeReservation(reservation.getCodeReservation())
                .Ville_depart(reservation.getVoyage().getDestination().getVilleDepart().getNom_Ville())
                .Ville_arrivée(reservation.getVoyage().getDestination().getVilleArrivee().getNom_Ville())
                
                .dateDepart(reservation.getVoyage().getDateDepart())
                .heureDepart(reservation.getVoyage().getHeure_depart())
                .Montant_à_payer(reservation.getPaiement().getMontant())
                .tarif(reservation.getVoyage().getTarif())
                .imma_car(reservation.getVoyage().getCar().getImma_car())
                // .nomCompagnie(reservation.getVoyage().getCompagnie().getNomCompagnie())
                .nbre_place_reservé(reservation.getNombreticket_reservation())
                .Nom_gare(reservation.getVoyage().getGare().getNom_gare())
                .Nom_client(reservation.getPaiement().getUser().getLastname())
                .build();
    }
}
