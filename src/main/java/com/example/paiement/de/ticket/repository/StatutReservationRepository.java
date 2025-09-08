package com.example.paiement.de.ticket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.example.paiement.de.ticket.entity.StatutReservation;


@Repository
public interface StatutReservationRepository extends JpaRepository<StatutReservation, Long>{

}
