package com.ahmedtp.gestionproduitspharmacie.repository;

import com.ahmedtp.gestionproduitspharmacie.entity.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FournisseurRepository extends JpaRepository<Fournisseur, Long> {
}