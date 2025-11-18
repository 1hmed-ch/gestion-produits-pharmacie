package com.ahmedtp.gestionproduitspharmacie.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "tag")
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String libelle;

    @ManyToMany(mappedBy = "tags")
    private List<Produit> produits = new ArrayList<>();

    public Tag() {}

    public Tag(String libelle) {
        this.libelle = libelle;
    }

}