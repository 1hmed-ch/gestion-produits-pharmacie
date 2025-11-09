package com.ahmedtp.gestionproduitspharmacie.repository;

import com.ahmedtp.gestionproduitspharmacie.entity.DetailProduit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailProduitRepository extends JpaRepository<DetailProduit, Long> {
}