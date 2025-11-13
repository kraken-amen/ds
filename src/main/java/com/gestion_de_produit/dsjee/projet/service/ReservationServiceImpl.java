package com.gestion_de_produit.dsjee.projet.service;

import com.gestion_de_produit.dsjee.projet.entities.Chambre;
import com.gestion_de_produit.dsjee.projet.entities.Client;
import com.gestion_de_produit.dsjee.projet.entities.Reservation;
import com.gestion_de_produit.dsjee.projet.entities.Servicee;
import com.gestion_de_produit.dsjee.projet.repos.ChambreRepos;
import com.gestion_de_produit.dsjee.projet.repos.ClientRepos;
import com.gestion_de_produit.dsjee.projet.repos.ReservationRepos;
import com.gestion_de_produit.dsjee.projet.repos.ServiceeRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Provider;
import java.util.List;
@Service

public class ReservationServiceImpl implements ReservationService {
    @Autowired
    private ClientRepos clientRepos;
    @Autowired
    private ReservationRepos reservationRepos;
    @Autowired
    private ServiceeRepos serviceRepos;
    @Autowired
    private ChambreRepos chambreRepos;
    @Override
    public Client ajouterClient(Client client) {
        return clientRepos.save(client);
    }

    @Override
    public Chambre ajouterChambre(Chambre chambre) {
        return chambreRepos.save(chambre);
    }

    @Override
    public Servicee ajouterService(Servicee service) {
        return serviceRepos.save(service);
    }

    @Override
    public Reservation ajouterReservationEtAffecter(Client client, Chambre chambre, List<Servicee> services, Reservation reservation) {
        reservationRepos.findById(client.getId());
        chambreRepos.findById(client.getId());
        serviceRepos.findById(client.getId());
        reservationRepos.findById(client.getId());

        return reservationRepos.save(reservation);
    }

}
