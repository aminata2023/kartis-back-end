package com.example.paiement.de.ticket.service;

import com.example.paiement.de.ticket.entity.Users;
import com.example.paiement.de.ticket.dto.UserDTO;
import com.example.paiement.de.ticket.dto.request.UserRequest;

import java.util.List;
import java.util.Optional;

public interface UserService {

    Users createUser(UserRequest userRequest);

    Optional<Users> findByUsername(String username);
    Users findUsers(String username);

    Users getCurrentUserUsers();
    List<Users> findAll();


    List<UserDTO> getUsersByRoleClient();
}
