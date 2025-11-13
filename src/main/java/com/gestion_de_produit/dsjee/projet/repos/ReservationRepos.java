package com.gestion_de_produit.dsjee.projet.repos;

import com.gestion_de_produit.dsjee.projet.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepos extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClient(Long idClient);
}
