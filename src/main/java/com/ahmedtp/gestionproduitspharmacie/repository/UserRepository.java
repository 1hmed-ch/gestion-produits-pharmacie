package com.ahmedtp.gestionproduitspharmacie.repository;

import com.ahmedtp.gestionproduitspharmacie.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
