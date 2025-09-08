package com.example.paiement.de.ticket.repository;

import com.example.paiement.de.ticket.entity.Paiement;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.stereotype.Repository;



@Repository
public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    // Paiement findByReservation(Reservation reservation);

   // List<Paiement> findByUserId(Long userId);


   Optional<Paiement> findByNumero(String numero);
    @Query("SELECT nc FROM Paiement nc  " + "JOIN nc.user ma " + "WHERE ma.id_user = :id_user ")  
     List<Paiement>findByIdUser(long id_user);
}
