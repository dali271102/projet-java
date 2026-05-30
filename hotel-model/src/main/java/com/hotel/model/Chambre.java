package com.hotel.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "chambres")
public class Chambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero", unique = true, nullable = false)
    private String numero;

    @Column(name = "type")
    private String type;

    @Column(name = "prix_par_nuit")
    private double prixParNuit;

    @Column(name = "disponible")
    private boolean disponible = true;

    @Column(name = "description")
    private String description;

    @Override
    public String toString() {
        return numero + " - " + type + " (" + prixParNuit + " DH)";
    }
}