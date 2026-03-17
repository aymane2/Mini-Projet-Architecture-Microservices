package com.studinfo.jpa.jpa_test.service;

import com.studinfo.jpa.jpa_test.models.Order;
import com.studinfo.jpa.jpa_test.repositories.OrderRepository;
import com.studinfo.jpa.jpa_test.dto.ProductDTO;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final CatalogService catalogService;

    public OrderService(OrderRepository repository, CatalogService catalogService) {
        this.repository = repository;
        this.catalogService = catalogService;
    }

    public Order createOrder(Long productId, int quantity) {
        ProductDTO product;

        // 1. Appeler catalog-service via CatalogService
        try {
            product = catalogService.getProductById(productId);
        } catch (RestClientException e) {
            // Si le catalogue est indisponible
            throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE, "Service catalogue indisponible"
            );
        }

        // 2. Produit inexistant
        if (product == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Produit non trouvé !"
            );
        }

        // 3. Vérifier le stock
        if (product.getStock() < quantity) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Stock insuffisant !"
            );
        }

        // 4. Créer la commande
        Order order = new Order();
        order.setProductId(productId);
        order.setProductName(product.getName());
        order.setQuantity(quantity);
        order.setUnitPrice(product.getPrice());
        order.setTotalPrice(quantity * product.getPrice());
        order.setOrderDate(LocalDateTime.now());

        repository.save(order);

        // 5. Mettre à jour le stock via CatalogService
        catalogService.updateProductStock(productId, product.getStock() - quantity);

        return order;
    }
}