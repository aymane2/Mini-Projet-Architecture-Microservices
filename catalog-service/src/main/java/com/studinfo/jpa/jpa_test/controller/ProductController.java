package com.studinfo.jpa.jpa_test.controller;

import com.studinfo.jpa.jpa_test.models.Product;
import com.studinfo.jpa.jpa_test.repositories.ProductRepository;
import org.springframework.web.bind.annotation.*;
import com.studinfo.jpa.jpa_test.dto.StockDTO;


import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    // Ajouter un produit
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return repository.save(product);
    }

    // Lister tous les produits
    @GetMapping
    public List<Product> getProducts() {
        return repository.findAll();
    }

    // Récupérer un produit par ID
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // Supprimer un produit
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // Mettre à jour un produit
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return repository.findById(id)
                .map(existingProduct -> {
                    existingProduct.setName(product.getName());
                    existingProduct.setDescription(product.getDescription());
                    existingProduct.setPrice(product.getPrice());
                    existingProduct.setStock(product.getStock());
                    return repository.save(existingProduct);
                })
                .orElseGet(() -> {
                    // Si le produit n'existe pas, on peut soit créer un nouveau, soit renvoyer null
                    product.setId(id);
                    return repository.save(product);
                });
    }
    @PutMapping("/{id}/stock")
    public Product updateStock(@PathVariable Long id, @RequestBody StockDTO stockDto) {
        return repository.findById(id)
                .map(product -> {
                    product.setStock(stockDto.getStock());
                    return repository.save(product);
                })
                .orElseThrow(() -> new RuntimeException("Produit non trouvé !"));
    }
}