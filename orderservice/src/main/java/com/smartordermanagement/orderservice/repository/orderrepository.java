package com.smartordermanagement.orderservice.repository;


import com.smartordermanagement.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface orderrepository extends JpaRepository<Order, Long> {
}