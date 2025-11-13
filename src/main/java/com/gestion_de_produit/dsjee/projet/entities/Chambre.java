package com.gestion_de_produit.dsjee.projet.entities;

import jakarta.persistence.*;

@Entity
public class Chambre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String numero;
    private String type;
    private Double prixParNuit;

    public Chambre() {
    }

    public Chambre(String numero, String type, Double prixParNuit) {
        this.numero = numero;
        this.type = type;
        this.prixParNuit = prixParNuit;
    }
    @OneToOne(mappedBy = "chambre")
    private Reservation reservation;
}
