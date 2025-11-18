package com.ahmedtp.gestionproduitspharmacie.service;

import com.ahmedtp.gestionproduitspharmacie.entity.User;
import com.ahmedtp.gestionproduitspharmacie.entity.Role;
import com.ahmedtp.gestionproduitspharmacie.repository.UserRepository;
import com.ahmedtp.gestionproduitspharmacie.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class InitData implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public InitData(RoleRepository roleRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create roles if not exist
        if (roleRepository.findByName("ADMIN").isEmpty()) {
            Role adminRole = new Role(); adminRole.setName("ADMIN");
            roleRepository.save(adminRole);
        }
        if (roleRepository.findByName("PHARMACIEN").isEmpty()) {
            Role pharmaRole = new Role(); pharmaRole.setName("PHARMACIEN");
            roleRepository.save(pharmaRole);
        }
        if (roleRepository.findByName("CAISSIER").isEmpty()) {
            Role caisseRole = new Role(); caisseRole.setName("CAISSIER");
            roleRepository.save(caisseRole);
        }
        if (roleRepository.findByName("CLIENT").isEmpty()) { // Add for completeness
            Role clientRole = new Role(); clientRole.setName("CLIENT");
            roleRepository.save(clientRole);
        }

        // Create users
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.getRoles().add(roleRepository.findByName("ADMIN").get());
            userRepository.save(admin);
        }
        if (userRepository.findByUsername("pharma").isEmpty()) {
            User pharma = new User();
            pharma.setUsername("pharma");
            pharma.setPassword(passwordEncoder.encode("pharma123"));
            pharma.getRoles().add(roleRepository.findByName("PHARMACIEN").get());
            userRepository.save(pharma);
        }
        if (userRepository.findByUsername("caisse").isEmpty()) {
            User caisse = new User();
            caisse.setUsername("caisse");
            caisse.setPassword(passwordEncoder.encode("caisse123"));
            caisse.getRoles().add(roleRepository.findByName("CAISSIER").get());
            userRepository.save(caisse);
        }
        if (userRepository.findByUsername("client").isEmpty()) {
            User client = new User();
            client.setUsername("client");
            client.setPassword(passwordEncoder.encode("client123"));
            client.getRoles().add(roleRepository.findByName("CLIENT").get());
            userRepository.save(client);
        }
    }
}
