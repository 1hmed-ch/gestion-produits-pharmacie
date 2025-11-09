package com.ahmedtp.gestionproduitspharmacie.repository;

import com.ahmedtp.gestionproduitspharmacie.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {
}