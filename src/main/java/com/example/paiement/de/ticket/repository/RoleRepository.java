package com.example.paiement.de.ticket.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.paiement.de.ticket.entity.Roles;




@Repository
public interface RoleRepository extends JpaRepository<Roles, Long> {

  Optional<Roles> findById(long id);
}
