package com.example.paiement.de.ticket.dto;

import com.example.paiement.de.ticket.entity.Car;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarDto {

    private String num_car;
    private String imma_car;
    private String nom_chauffeur;
    private Long nbre_place;
    
    private String nomCompagnie;
 
    public static CarDto fromEntityCar(Car car){
        return CarDto.builder()
                .nomCompagnie(car.getGare().getNom_compagnie())
                .num_car(car.getNum_car())
                .nom_chauffeur(car.getNom_chauffeur())
                .imma_car(car.getImma_car())
                .nbre_place(car.getNbre_place())
                /*.vehicule(VehiculeDto.fromEntity(compagnie.getVehicule()))
                .ville(VilleDto.fromEntity(compagnie.getVille()))*/
               //.code(compagnie.)
                .build();
    }
}