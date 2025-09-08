package com.example.paiement.de.ticket.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Sort;

import com.example.paiement.de.ticket.entity.Car;


@EnableJpaRepositories
@Repository
public interface CarRepository extends JpaRepository<Car, Long>{
  
    @Query("SELECT nc FROM Car nc  " + "JOIN nc.gare ma " + "WHERE ma.id_gare = :id_gare ")  
     List<Car>findByIdGare(long id_gare);

  // Compter le nombre de voitures pour une gare spécifique
    @Query("SELECT COUNT(c) FROM Car c WHERE c.gare.id_gare = :gareId")
    long countByGareId(@Param("gareId") long gareId);

     // Trouver les voitures pour une gare spécifique avec tri
     @Query("SELECT c FROM Car c WHERE c.gare.id_gare = :gareId")
     List<Car> findByGareId(@Param("gareId") long gareId, Sort sort);

}
