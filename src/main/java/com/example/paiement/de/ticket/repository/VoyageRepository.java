package com.example.paiement.de.ticket.repository;


import com.example.paiement.de.ticket.entity.Voyage;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.Date;
import java.util.List;

import java.util.Set;




@Repository
public interface VoyageRepository extends JpaRepository<Voyage, Long> {

  Voyage findByNumeroVoyage(String numeroVoyage);

    List<Voyage> findByDateDepart(Date dateDepart );

     @Query("SELECT nc FROM Voyage nc  " + "JOIN nc.users ma " + "WHERE ma.id_user = :id_user ")  
     List<Voyage>findByIdUser(long id_user);

     @Query("SELECT v FROM Voyage v " +
     "JOIN v.destination d " +
     "JOIN d.villeDepart vd " +
     "JOIN d.villeArrivee va " +
     "WHERE vd.nom_Ville = :ville_depart " +
     "AND va.nom_Ville = :ville_arrivee " +
     "AND v.dateDepart = :dateDepart")
List<Voyage> TrouverReservation(
     @Param("ville_depart") String villeDepart, 
     @Param("ville_arrivee") String villeArrivee, 
     @Param("dateDepart") Date dateDepart);

   // Compter le nombre de voyages pour une gare spécifique
   @Query("SELECT COUNT(v) FROM Voyage v WHERE v.gare.id_gare = :gareId")
   long countByGareId(@Param("gareId") long gareId);    
   
    // Trouver les voyages pour une gare spécifique
    @Query("SELECT v FROM Voyage v WHERE v.gare.id_gare = :gareId")
    List<Voyage> findByGareId(@Param("gareId") long gareId);

 
    @Query("SELECT COUNT(v) > 0 FROM Voyage v WHERE v.car.id_car = :id_car")
boolean existsByCarId(@Param("id_car") long id_car);

@Query("SELECT v.car.id_car FROM Voyage v WHERE v.gare.id_gare = :gareId AND v.car IS NOT NULL")
    Set<Long> findAssignedCarIdsForGare(@Param("gareId") Long gareId);
   
}