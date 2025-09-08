package com.example.paiement.de.ticket.repository;

import com.example.paiement.de.ticket.entity.Ville;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface VilleRepository extends JpaRepository<Ville, Long> {
  // Optional<Ville>findById_ville(long id_ville);
  // Ville findByNom_Ville(String nom_Ville);
}
