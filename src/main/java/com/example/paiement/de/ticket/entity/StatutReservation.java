package com.example.paiement.de.ticket.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder

@Table(name = "StatutReservation")
public class StatutReservation implements Serializable {
       @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idStatut_reservation")
    private long id_reservation;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private StatutReservationEnum libelles;

   @OneToMany(mappedBy = "statutreservation", fetch = FetchType.LAZY,
    cascade = CascadeType.ALL)
    List<Reservation> Reservation;


}
