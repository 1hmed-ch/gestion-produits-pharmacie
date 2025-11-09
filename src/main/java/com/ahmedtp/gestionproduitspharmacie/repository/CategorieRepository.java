package com.ahmedtp.gestionproduitspharmacie.repository;

import com.ahmedtp.gestionproduitspharmacie.entity.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Long> {
}