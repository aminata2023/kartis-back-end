package com.example.paiement.de.ticket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;


@Entity
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
@Table(name = "reservation")
public class Reservation extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reservation")
    private long id_reservation;

   // @Column(name = "codeReservation" , unique = true, length = 50, nullable = false)
    private String codeReservation;

 
    private Long nombreticket_reservation;

    @Temporal(TemporalType.DATE)
    private Date dateDepart;

 
    @Temporal(TemporalType.DATE)
    private Date heure_depart;

 private String Ville_depart;

 private String Ville_arrivée;
 



    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    private Users user;

    @ManyToOne
    @JoinColumn(name = "id_voyage", nullable = false)
    private Voyage  voyage;

    
    @ManyToOne
    @JoinColumn(name = "id_statutreservation", nullable = false)
    private StatutReservation statutreservation;

   
  
   @ManyToOne
   @JoinColumn(name = "id_paiement", nullable = false)
   private Paiement paiement;

}
