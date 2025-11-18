package com.ahmedtp.gestionproduitspharmacie.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "detailProduit")
public class DetailProduit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fabricant;
    private String paysOrigine;
    private String composition;
    private String dosage;
    private String indications;

    @OneToOne(mappedBy = "detailProduit")
    private Produit produit;

    public DetailProduit() {}

    public DetailProduit(String fabricant, String paysOrigine, String composition, String dosage, String indications) {
        this.fabricant = fabricant;
        this.paysOrigine = paysOrigine;
        this.composition = composition;
        this.dosage = dosage;
        this.indications = indications;
    }

}