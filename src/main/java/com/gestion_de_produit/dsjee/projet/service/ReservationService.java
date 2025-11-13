package com.gestion_de_produit.dsjee.projet.service;

import com.gestion_de_produit.dsjee.projet.entities.Chambre;
import com.gestion_de_produit.dsjee.projet.entities.Client;
import com.gestion_de_produit.dsjee.projet.entities.Reservation;
import com.gestion_de_produit.dsjee.projet.entities.Servicee;

import java.security.Provider;
import java.util.List;

public interface ReservationService {
    Client ajouterClient(Client client);
    Chambre ajouterChambre(Chambre chambre);
    Servicee ajouterService(Servicee service);

    Reservation ajouterReservationEtAffecter(Client client, Chambre chambre, List<Servicee> services, Reservation reservation);
}
