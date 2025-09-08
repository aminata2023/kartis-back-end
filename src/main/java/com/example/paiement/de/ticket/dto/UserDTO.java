package com.example.paiement.de.ticket.dto;

import com.example.paiement.de.ticket.entity.TypesRoles;
import com.example.paiement.de.ticket.entity.Users;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class UserDTO {
    private Long id;
    private String firstname;
    private String lastName;
    private String username;
    private String password;
    private String telephone; 
    private TypesRoles role;


    public static UserDTO fromEntity(Users user){
        return UserDTO.builder()
                .id(user.getId_user())
                .firstname(user.getFirstname())
                .lastName(user.getLastname())
                .username(user.getUsername())
                .password(user.getPassword())
                 .telephone(user.getTelephone())
                .role(user.getRole().getLibelle())
                .build();
    }
}


