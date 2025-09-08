package com.example.paiement.de.ticket.repository;

import com.example.paiement.de.ticket.entity.Destination;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DestinationRepository extends JpaRepository<Destination, Long> {
}
