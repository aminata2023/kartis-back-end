package com.example.paiement.de.ticket.entity;


import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@Entity
@Builder
@NoArgsConstructor
@Table(name = "ville")
public class Ville {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ville")
    private long id_ville;

    private String nom_Ville;

    private String nom_Commune;

    private String nom_quartier;

    @OneToMany(mappedBy = "ville", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Gare> gare;

    @OneToMany(mappedBy = "villeDepart", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Destination> destinationsDepart;

    @OneToMany(mappedBy = "villeArrivee", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Destination> destinationsArrivee;

}
