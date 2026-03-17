package com.studinfo.jpa.jpa_test.service;

import com.studinfo.jpa.jpa_test.dto.ProductDTO;
import com.studinfo.jpa.jpa_test.dto.StockDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CatalogService {

    private final RestTemplate restTemplate;

    public CatalogService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Récupérer un produit par ID depuis le catalogue
    public ProductDTO getProductById(Long productId) {
        String url = "http://localhost:8080/api/products/" + productId;
        return restTemplate.getForObject(url, ProductDTO.class);
    }

    // Mettre à jour le stock d’un produit
    public void updateProductStock(Long productId, int newStock) {
        String url = "http://localhost:8080/api/products/" + productId + "/stock";
        StockDTO stockDTO = new StockDTO();
        stockDTO.setStock(newStock);
        restTemplate.put(url, stockDTO);
    }
}