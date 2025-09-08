package com.example.paiement.de.ticket.service.Impl;

import com.example.paiement.de.ticket.entity.Ville;

import com.example.paiement.de.ticket.repository.VilleRepository;
import com.example.paiement.de.ticket.service.VilleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class VilleServiceImpl implements VilleService {

    @Autowired
    private VilleRepository villeRepository;



//    @Override
//    public void creerStatutVilles(){
//        creerVille(StatutVille.DALOA);
//        creerVille(StatutVille.BOUAKE);
//        creerVille(StatutVille.ABIDJAN);
//        creerVille(StatutVille.KOROGHO);
//        creerVille(StatutVille.YAMOUSSOUKRO);
//    }

//    @Override
//    public Void creerVille(StatutVille statutVille) {
//        VilleRequest villeRequest = new VilleRequest();
////        villeRequest.setNomVilleArrivee(statutVille.name());
//        //villeRequest.setNumeroBillet(statutVille.name());
//        villeRequest.setNumeroVoyage(statutVille.name());
//        //villeRequest.setStatutVille(String.valueOf(Boolean.TRUE));//canalRequest.setStatut(Boolean.TRUE);
//        create(villeRequest);
//        return null;
//    }


//   @Override
//    public Ville create(VilleRequest villeRequest) {
//       /* Ville ville = new Ville();
//        ville.setNomVille("ABIDJAN");
//        ville.setNomVille("YAMOUSSOUKRO");
//        ville.setNomVille("BOUAKE");
//        ville.setNomVille("DALOA");
//        ville.setNomVille("KOROGHO");*/
//        return null
//    }

//     @Override
//     public Ville findByIdVille(Long id) {
//         return villeRepository.findById(id).orElse(null);
//     }

//    @Override
//     public Ville findByNomVille(String nomVille) {
//       /* Ville ville = villeRepository.findByNomVille(nomVille);
//        if (ville==null){
//            log.info("ville nomville %d not found".formatted(nomVille));
//            throw new VilleNotFoundException();
//        }

//         */
//       /* Ville ville = villeRepository.findByNomVille(nomVille);
//        if (ville == null) {
//            log.info("Ville with name {} not found", nomVille);
//            throw new VilleNotFoundException();
//        }
//        return ville;*/
//        return villeRepository.findByNom_Ville(nomVille);

//     }

    @Override
    public List<Ville> findAll() {
        return villeRepository.findAll();
    }


}
