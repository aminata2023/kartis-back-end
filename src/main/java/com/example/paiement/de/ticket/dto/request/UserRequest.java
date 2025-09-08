package com.example.paiement.de.ticket.dto.request;



import lombok.Data;

@Data
public class UserRequest {

    private String firstname;
    private String lastname;
    //numero de telephone
    private String username;
    private String password;
    private String Telephone;
    private Long role;
    private Boolean actif = true;

}
