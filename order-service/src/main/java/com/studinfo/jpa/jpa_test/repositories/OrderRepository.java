package com.studinfo.jpa.jpa_test.repositories;

import com.studinfo.jpa.jpa_test.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}