package com.ahmedtp.gestionproduitspharmacie.controller;

import com.ahmedtp.gestionproduitspharmacie.entity.Produit;
import com.ahmedtp.gestionproduitspharmacie.repository.CategorieRepository;
import com.ahmedtp.gestionproduitspharmacie.repository.FournisseurRepository;
import com.ahmedtp.gestionproduitspharmacie.repository.ProduitRepository;
import com.ahmedtp.gestionproduitspharmacie.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/produits")
public class ProduitController {

    @Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private FournisseurRepository fournisseurRepository;

    @Autowired
    private TagRepository tagRepository;

    // Display all products
    @GetMapping
    public String listProduits(Model model) {
        System.out.println("=== ProduitController.listProduits() CALLED ===");
        List<Produit> produits = produitRepository.findAll();
        System.out.println("Found " + produits.size() + " products");

        for (Produit p : produits) {
            System.out.println("Product: " + p.getNom() + ", Category: " +
                    (p.getCategorie() != null ? p.getCategorie().getNom() : "null"));
        }

        model.addAttribute("produits", produits);
        return "produits/list";
    }

    // Display product details
    @GetMapping("/{id}")
    public String viewProduit(@PathVariable Long id, Model model) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produit non trouvé id: " + id));
        model.addAttribute("produit", produit);
        return "produits/view";
    }

    // Show create product form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("produit", new Produit());
        model.addAttribute("categories", categorieRepository.findAll());
        model.addAttribute("fournisseurs", fournisseurRepository.findAll());
        model.addAttribute("tags", tagRepository.findAll());
        return "produits/form";
    }

    // Show edit product form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produit non trouvé id: " + id));
        model.addAttribute("produit", produit);
        model.addAttribute("categories", categorieRepository.findAll());
        model.addAttribute("fournisseurs", fournisseurRepository.findAll());
        model.addAttribute("tags", tagRepository.findAll());
        return "produits/form";
    }

    // Handle product form submission
    @PostMapping("/save")
    public String saveProduit(@ModelAttribute Produit produit) {
        produitRepository.save(produit);
        return "redirect:/produits";
    }

    // Delete product
    @GetMapping("/delete/{id}")
    public String deleteProduit(@PathVariable Long id) {
        produitRepository.deleteById(id);
        return "redirect:/produits";
    }
}