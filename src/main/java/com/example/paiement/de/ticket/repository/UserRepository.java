package com.example.paiement.de.ticket.repository;

import com.example.paiement.de.ticket.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByUsername(String username);
    //Users findByUsername(String username);
   // List<Users> findAllByOrderById_userDesc();
    // Canal findByCode(String code);
    Optional<Users>  findByUsernameAndPassword(String username, String password);
    Optional<Users> findBytelephone(String telephone);

    

}
