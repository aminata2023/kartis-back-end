package com.example.paiement.de.ticket.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import com.example.paiement.de.ticket.entity.Gare;


@Repository
@EnableJpaRepositories
public interface gareRepository extends JpaRepository<Gare, Long> {

     @Query("SELECT nc FROM Gare nc  " + "JOIN nc.user ma " + "WHERE ma.id_user = :id_user ")  
     Optional<Gare> findByIdUser(long id_user);
     
}
