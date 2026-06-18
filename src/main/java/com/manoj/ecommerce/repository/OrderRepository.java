package com.manoj.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manoj.ecommerce.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}