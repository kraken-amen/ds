package com.gestion_de_produit.dsjee.projet.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Servicee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nom;
    private Double prix;

    public Servicee() {
    }

    public Servicee(String nom, Double prix) {
        this.nom = nom;
        this.prix = prix;
    }
    @ManyToMany(mappedBy = "services")
    private List<Reservation> reservations;
}
