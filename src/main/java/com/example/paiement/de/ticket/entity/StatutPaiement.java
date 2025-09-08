
package com.example.paiement.de.ticket.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Builder
@Table(name = "statutPaiement")
public class StatutPaiement implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id_statutpaiement;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private StatutPaiementEnum libelle;

    

     @OneToMany(mappedBy = "statutpaiement", fetch = FetchType.LAZY,
    cascade = CascadeType.ALL)
    List<Paiement> paiement;

      
}