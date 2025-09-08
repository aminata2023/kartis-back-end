package com.example.paiement.de.ticket.dto.request;

import lombok.Builder;
import lombok.Data;


@Builder
@Data
public class ReservationRequest {
   // private Long nombreReservation;
   // private String numeroVoyage;
  private Long id_voyage;
  private Long id_user;
  private Long nombreticket_reservation;

    
  //  private String nomCompagnie;
  

}
