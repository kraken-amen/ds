package com.gestion_de_produit.dsjee.projet.entities;

import jakarta.persistence.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    public Reservation() {
    }

    public Reservation(LocalDate dateDebut, LocalDate dateFin) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }
    @ManyToOne
    @JoinColumn(name="id_client")
    private Client client;

    @OneToOne
    @JoinColumn(name = "id_chambre")
    private Chambre chambre;
    @ManyToMany
    @JoinTable(name = "Reservation-Service",
            joinColumns = {@JoinColumn(name = "idres")},
            inverseJoinColumns = {@JoinColumn(name = "idser")})
    private List<Servicee> services;
}