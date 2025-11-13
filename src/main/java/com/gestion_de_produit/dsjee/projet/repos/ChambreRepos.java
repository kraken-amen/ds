package com.gestion_de_produit.dsjee.projet.repos;

import com.gestion_de_produit.dsjee.projet.entities.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChambreRepos extends JpaRepository<Chambre, Long> {
}
