package com.example.paiement.de.ticket.dto.request;

import java.sql.Date;
import java.time.LocalTime;

import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Data
public class VoyageRequest {
 
      // @Column(name = "numeroVoyage" , unique = true, length = 50, nullable = false)
      private String numeroVoyage;
      private Long tarif;
      @Temporal(TemporalType.DATE)
      private Date dateDepart;
      
      private LocalTime heure_depart;
   
      private Long user_id;
     // private  Long statut;
      private Long gare_id;
      private Long car_id;
      private Long destination_id;
     
  
}
