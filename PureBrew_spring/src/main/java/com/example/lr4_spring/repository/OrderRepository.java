package com.example.lr4_spring.repository;

import com.example.lr4_spring.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Integer>
{
  List<Order> findByNameContainingIgnoreCase(String name);

}