package com.gestion_de_produit.dsjee.Reservation;
import org.junit.jupiter.api.Test;
import com.gestion_de_produit.dsjee.projet.entities.Chambre;
import com.gestion_de_produit.dsjee.projet.entities.Client;
import com.gestion_de_produit.dsjee.projet.entities.Reservation;
import com.gestion_de_produit.dsjee.projet.entities.Servicee;
import com.gestion_de_produit.dsjee.projet.repos.ChambreRepos;
import com.gestion_de_produit.dsjee.projet.repos.ClientRepos;
import com.gestion_de_produit.dsjee.projet.repos.ReservationRepos;
import com.gestion_de_produit.dsjee.projet.repos.ServiceeRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
class reservationApplicationTest {
    @Autowired
    private ClientRepos clientRepos;
    @Autowired
    private ChambreRepos chambreRepos;
    @Autowired
    private ServiceeRepos serviceeRepos;
    @Autowired
    private ReservationRepos reservationRepos;
    @Test
    public void ajouterClient() {
        Client client = new Client("Trabelsi","Sami","sami.trabelsi@gmail.com");
        clientRepos.save(client);
    }

    @Test
    void ajouterChambre() {
        Chambre chambre= new Chambre("202","Double",150.0);
        Chambre chambre1= new Chambre("305","Suite",250.0);
        chambreRepos.save(chambre);
        chambreRepos.save(chambre1);
    }
    @Test
    void ajouterServicee() {
        Servicee service1= new Servicee("Petit-dejeuner",20.0);
        Servicee service2= new Servicee("spa",50.0);
        serviceeRepos.save(service1);
        serviceeRepos.save(service2);
    }
    @Test
    void ajouterReservation() {
        Reservation reservation=new Reservation(LocalDate.of(2025,03,10),LocalDate.of(2025,03,13));
        reservationRepos.save(reservation);
    }
}
