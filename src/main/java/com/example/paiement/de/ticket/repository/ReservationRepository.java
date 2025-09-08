package com.example.paiement.de.ticket.repository;


import com.example.paiement.de.ticket.entity.Reservation;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    Optional <Reservation> findByCodeReservation(String codeReservation);

    
    @Query("SELECT nc FROM Reservation nc  " + "JOIN nc.user ma " + "WHERE ma.id_user = :id_user ")  
     List<Reservation>findByIdUser(long id_user);
}
