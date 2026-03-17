package com.studinfo.jpa.jpa_test.controller;

import com.studinfo.jpa.jpa_test.models.Order;
import com.studinfo.jpa.jpa_test.service.OrderService;
import com.studinfo.jpa.jpa_test.repositories.OrderRepository;
import org.springframework.web.bind.annotation.*;
import com.studinfo.jpa.jpa_test.dto.CreateOrderDTO;
import com.studinfo.jpa.jpa_test.dto.ProductDTO;
import com.studinfo.jpa.jpa_test.dto.StockDTO;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository repository;
    private final OrderService service;

    public OrderController(OrderRepository repository, OrderService service) {
        this.repository = repository;
        this.service = service;
    }

    // Lister toutes les commandes
    @GetMapping
    public List<Order> getOrders() {
        return repository.findAll();
    }

    // Récupérer une commande par ID
    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // Créer une commande
    @PostMapping
    public Order createOrder(@RequestBody CreateOrderDTO dto) {
        return service.createOrder(dto.getProductId(), dto.getQuantity());
    }

    @GetMapping("/test")
    public String test() {
        return "Order service is running!";
    }
}