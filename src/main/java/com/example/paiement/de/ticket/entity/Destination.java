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
@Table(name = "destination")
public class Destination {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_destination")
    private long id_destination;

    @ManyToOne
    @JoinColumn(name = "ville_depart", referencedColumnName = "id_ville")
    private Ville villeDepart;

    @ManyToOne
    @JoinColumn(name = "ville_arrivee", referencedColumnName = "id_ville")
    private Ville villeArrivee;

     // Relation avec la classe voyage
     @OneToMany(mappedBy = "destination", fetch = FetchType.LAZY,
     cascade = CascadeType.ALL)
private List<Voyage> voyage;
}
